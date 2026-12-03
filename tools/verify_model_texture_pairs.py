#!/usr/bin/env python3
"""Strict source-pair gate for all transferred UP2 entity models and atlases."""

from __future__ import annotations

import argparse
import hashlib
import json
import re
import sys
from pathlib import Path

from PIL import Image

TOOLS_DIR = Path(__file__).resolve().parent
if str(TOOLS_DIR) not in sys.path:
    sys.path.insert(0, str(TOOLS_DIR))
import verify_model_uvs


def read_text(path: Path) -> str:
    if not path.is_file():
        raise AssertionError(f"Required file is missing: {path}")
    return path.read_text(encoding="utf-8")


def extract_method(source: str, signature: str) -> str:
    match = re.search(signature, source, flags=re.MULTILINE)
    if not match:
        raise AssertionError(f"Method not found: {signature}")
    opening = source.find("{", match.end())
    if opening < 0:
        raise AssertionError(f"Method has no body: {signature}")
    depth = 0
    quoted = escaped = False
    for index in range(opening, len(source)):
        char = source[index]
        if quoted:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == '"':
                quoted = False
            continue
        if char == '"':
            quoted = True
        elif char == "{":
            depth += 1
        elif char == "}":
            depth -= 1
            if depth == 0:
                return re.sub(r"\s+", "", source[match.start():index + 1])
    raise AssertionError(f"Unclosed method: {signature}")


def create_body_layer(source: str) -> str:
    return extract_method(source, r"public\s+static\s+LayerDefinition\s+createBodyLayer\s*\(\s*\)")


def resource_refs(source: str) -> list[str]:
    values = re.findall(r'\bmodPrefix\s*\(\s*"([^"]+)"', source)
    values += re.findall(
        r'new\s+ResourceLocation\s*\(\s*"unusual_prehistory"\s*,\s*"([^"]+)"',
        source,
    )
    return list(dict.fromkeys(value for value in values if value.startswith("textures/")))


def validate_renderer(source: str, entry: dict, label: str, mode_key: str) -> list[str]:
    cls = re.escape(entry["class"])
    if entry.get("target_renderer_mode") == "adult_baby":
        model_type = rf"(?:{cls}Model|UP2Model\s*<\s*{cls}\s*>)"
    else:
        model_type = rf"{cls}Model"
    if not re.search(rf"\bMobRenderer\s*<\s*{cls}\s*,\s*{model_type}\s*>", source):
        raise AssertionError(f"{label}: MobRenderer model type does not match the declared creature renderer pattern.")
    constant = re.escape(entry["layer_constant"])
    if not re.search(rf"context\.bakeLayer\s*\(\s*UP2ModelLayers\.{constant}\s*\)", source):
        raise AssertionError(f"{label}: renderer does not bake UP2ModelLayers.{entry['layer_constant']}.")

    refs = resource_refs(source)
    mode = entry[mode_key]
    if mode == "static":
        expected = entry["target_resource"] if mode_key != "donor_renderer_mode" else entry["donor_renderer_resource"]
        if refs != [expected]:
            raise AssertionError(f"{label}: expected renderer path [{expected}], found {refs}.")
    elif mode == "sleep":
        if mode_key != "target_renderer_mode":
            raise AssertionError(f"{label}: sleep texture selection is a target-only extension.")
        expected = [entry["target_resource"], entry["sleep_resource"]]
        if refs != expected:
            raise AssertionError(f"{label}: expected body/sleep renderer paths {expected}, found {refs}.")
        if not re.search(r"return\s+entity\.isEepy\s*\(\s*\)\s*\?\s*TEXTURE_EEPY\s*:\s*TEXTURE\s*;", source):
            raise AssertionError(f"{label}: sleep renderer must select TEXTURE_EEPY while entity.isEepy() is true.")
    elif mode == "adult_baby":
        expected = entry["target_resources"] if mode_key == "target_renderer_mode" else entry["donor_renderer_resources"]
        if refs != expected:
            raise AssertionError(f"{label}: expected adult/baby renderer paths {expected}, found {refs}.")
    elif mode == "variant":
        if not re.search(r"return\s+entity\.getVariantTexture\s*\(\s*\)\s*;", source):
            raise AssertionError(f"{label}: variant renderer must return entity.getVariantTexture().")
        if refs:
            raise AssertionError(f"{label}: variant renderer unexpectedly contains static paths {refs}.")
    else:
        raise AssertionError(f"{label}: unknown renderer mode {mode!r}.")
    return refs



def validate_renderer_layer(renderer_source: str, layer_source: str, entry: dict, asset: dict, label: str) -> None:
    layer_class = asset.get("renderer_layer_class")
    render_type = asset.get("render_type")
    if render_type and not layer_class:
        raise AssertionError(f"{label}: render_type requires renderer_layer_class.")
    if not layer_class:
        return
    if not re.fullmatch(r"[A-Za-z_][A-Za-z0-9_]*", layer_class):
        raise AssertionError(f"{label}: invalid renderer layer class name {layer_class!r}.")

    layer_name = re.escape(layer_class)
    if not re.search(
        rf"\bthis\s*\.\s*addLayer\s*\(\s*new\s+{layer_name}\s*\(\s*this\s*\)\s*\)\s*;",
        renderer_source,
    ):
        raise AssertionError(f"{label}: renderer does not attach {layer_class} to this entity renderer.")

    entity_name = re.escape(entry["class"])
    layer_type = (
        rf"\bclass\s+{layer_name}\s+extends\s+RenderLayer\s*<\s*"
        rf"{entity_name}\s*,\s*{entity_name}Model\s*>"
    )
    if not re.search(layer_type, layer_source):
        raise AssertionError(
            f"{label}: {layer_class} is not a RenderLayer<{entry['class']}, {entry['class']}Model>."
        )

    render_type_patterns = {
        "eyes": r"\bRenderType\s*\.\s*eyes\s*\(",
    }
    if render_type:
        pattern = render_type_patterns.get(render_type)
        if not pattern:
            raise AssertionError(f"{label}: unsupported required render type {render_type!r}.")
        if not re.search(pattern, layer_source):
            raise AssertionError(f"{label}: {layer_class} does not use RenderType.{render_type}().")


def validate_layer(layers: str, events: str, entry: dict, label: str) -> None:
    constant = re.escape(entry["layer_constant"])
    match = re.search(rf"\b{constant}\s*=\s*mainLayer\s*\(\s*\"([^\"]+)\"\s*\)", layers)
    if not match or match.group(1) != entry["layer_name"]:
        raise AssertionError(f"{label}: ModelLayerLocation ID mismatch.")
    model_class = re.escape(entry["class"])
    if not re.search(
        rf"registerLayerDefinition\s*\(\s*UP2ModelLayers\.{constant}\s*,"
        rf"\s*{model_class}Model::createBodyLayer\s*\)",
        events,
    ):
        raise AssertionError(f"{label}: model-layer registration is missing or points to another model.")


def validate_fallback(project_root: Path, entry: dict, label: str) -> None:
    fallback = entry.get("fallback")
    if not fallback:
        return
    source = read_text(project_root / fallback["owner"])
    method = extract_method(source, r"public\s+ResourceLocation\s+fallbackVariantTexture\s*\(\s*\)")
    if fallback.get("literal"):
        if fallback["literal"] not in resource_refs(method):
            raise AssertionError(f"{label}: fallback texture path does not match {fallback['literal']}.")
        return
    expected = fallback.get("resolved")
    if not expected or "textures/entity/mob/" not in method or '".png"' not in method:
        raise AssertionError(f"{label}: computed fallback path is not recognized.")
    if method.count("getPath()") < 2:
        raise AssertionError(f"{label}: fallback no longer derives a per-entity folder and filename.")
    entities = read_text(project_root / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java")
    if not re.search(rf'registerLivingEntity\s*\(\s*"{re.escape(fallback["entity_path"])}"\s*,', entities):
        raise AssertionError(f"{label}: entity registration path does not match computed fallback.")
    resolved_expected = (
        f"textures/entity/mob/{fallback['entity_path']}/{fallback['entity_path']}.png"
    )
    if expected != resolved_expected:
        raise AssertionError(f"{label}: manifest computed fallback path is inconsistent.")


def safe_texture_path(rel: Path) -> bool:
    return (
        not rel.is_absolute()
        and ".." not in rel.parts
        and bool(rel.parts)
        and rel.parts[0] == "textures"
    )


def validate_asset(project_root: Path, donor_root: Path, independent_root: Path, asset: dict, atlas_size: tuple[int, int], label: str, historical_root: Path | None = None) -> dict:
    target_rel, source_rel = Path(asset["target_path"]), Path(asset["source_path"])
    for rel in (target_rel, source_rel):
        if not safe_texture_path(rel):
            raise AssertionError(f"{label}: invalid asset path {rel}.")

    target = project_root / "src/main/resources/assets/unusual_prehistory" / target_rel
    if asset["source"] == "donor":
        source_root = donor_root / "src/main/resources/assets/unusual_prehistory"
    elif asset["source"] == "independent":
        source_root = independent_root / "src/main/resources/assets/unusual_prehistory"
    elif asset["source"] == "historical":
        if historical_root is None:
            raise AssertionError(f"{label}: historical asset source requires --historical-root.")
        source_root = historical_root / "src/main/resources/assets/unusual_prehistory"
    elif asset["source"] == "user_supplied":
        source_root = project_root / "src/main/resources/assets/unusual_prehistory"
    else:
        raise AssertionError(f"{label}: unsupported asset source {asset['source']!r}.")
    source = source_root / source_rel
    if not target.is_file():
        raise AssertionError(f"{label}: target PNG missing: {target}.")
    if not source.is_file():
        raise AssertionError(f"{label}: pinned source PNG missing: {source}.")

    target_bytes, source_bytes = target.read_bytes(), source.read_bytes()
    target_sha = hashlib.sha256(target_bytes).hexdigest()
    source_sha = hashlib.sha256(source_bytes).hexdigest()
    if target_bytes != source_bytes:
        raise AssertionError(
            f"{label}: target PNG differs from declared source (target={target_sha}, source={source_sha})."
        )
    try:
        with Image.open(target) as image:
            image.verify()
        with Image.open(target) as image:
            dimensions, image_format = image.size, image.format
    except Exception as exc:
        raise AssertionError(f"{label}: invalid PNG {target}: {exc}") from exc
    if image_format != "PNG":
        raise AssertionError(f"{label}: asset is {image_format}, not PNG.")
    expected_dimensions = tuple(asset.get("atlas_size", atlas_size))
    if dimensions != expected_dimensions:
        raise AssertionError(f"{label}: atlas dimensions {dimensions} do not match expected {expected_dimensions}.")

    owner = asset.get("resource_owner")
    if owner:
        owner_refs = resource_refs(read_text(project_root / owner))
        resource_path = asset["target_path"]
        if not any(resource_path == reference or (reference.endswith("/") and resource_path.startswith(reference)) for reference in owner_refs):
            raise AssertionError(f"{label}: resource owner {owner} does not reference {asset['target_path']} or its containing resource directory; found {owner_refs}.")

    result = {
        "role": asset.get("role", "body"),
        "target_path": target_rel.as_posix(),
        "source": asset["source"],
        "source_path": source_rel.as_posix(),
        "sha256": target_sha,
        "dimensions": list(dimensions),
    }
    if asset.get("renderer_layer_class"):
        result["renderer_layer_class"] = asset["renderer_layer_class"]
    if asset.get("render_type"):
        result["render_type"] = asset["render_type"]
    return result


def replace_coelophysis_extension(source: str, target: str, restored: str, label: str) -> str:
    if source.count(target) != 1:
        raise AssertionError(f"Coelophysis {label} extension changed; review its historical adapter.")
    return source.replace(target, restored, 1)


def normalize_coelophysis_entity_source(source: str) -> str:
    """Normalize only known Forge adapters and explicitly documented UP3 combat additions."""
    for imported in (
        "import com.barlinc.unusual_prehistory.entity.ai.goals.CoelophysisAttackGoal;\n",
        "import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;\n",
        "import net.minecraft.world.entity.animal.Rabbit;\n",
    ):
        if source.count(imported) != 1:
            raise AssertionError("Coelophysis combat-extension import changed; review the historical adapter.")
        source = source.replace(imported, "", 1)

    sound_import = "import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;\n"
    if source.count(sound_import) != 1:
        raise AssertionError("Coelophysis historical sound import anchor changed.")
    source = source.replace(
        sound_import,
        sound_import + "import com.barlinc.unusual_prehistory.tags.UP2EntityTags;\n",
        1,
    )

    target_goals = """    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PrehistoricPanicGoal(this, 1.0D) {
            @Override
            public boolean canUse() {
                LivingEntity attacker = Coelophysis.this.getLastHurtByMob();
                if (attacker instanceof Player player
                        && Coelophysis.this.getTarget() == player
                        && Coelophysis.this.canRetaliateAgainst(player)
                        && !Coelophysis.this.isOnFire()
                        && !Coelophysis.this.isFreezing()) {
                    return false;
                }
                return super.canUse();
            }
        });
        this.goalSelector.addGoal(2, new EepyGoal(this));
        this.goalSelector.addGoal(3, new CoelophysisAttackGoal(this));
        this.goalSelector.addGoal(6, new TemptGoal(this, 1.0D, Ingredient.of(UP2ItemTags.DIET_CARNIVORE), false));
        this.goalSelector.addGoal(7, new PrehistoricWanderGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                LivingEntity attacker = Coelophysis.this.getLastHurtByMob();
                return attacker instanceof Player player
                        && Coelophysis.this.canRetaliateAgainst(player)
                        && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return super.canContinueToUse()
                        && Coelophysis.this.getTarget() instanceof Player player
                        && Coelophysis.this.canRetaliateAgainst(player);
            }
        });
        this.targetSelector.addGoal(1, new PrehistoricNearestAttackableTargetGoal<>(this, Rabbit.class, true));
    }

"""
    historical_goals = """    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PrehistoricPanicGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new EepyGoal(this));
        this.goalSelector.addGoal(6, new TemptGoal(this, 1.0D, Ingredient.of(UP2ItemTags.DIET_CARNIVORE), false));
        this.goalSelector.addGoal(7, new PrehistoricWanderGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new PrehistoricNearestAttackableTargetGoal<>(this, LivingEntity.class, 300, true, false, entity -> entity.getType().is(UP2EntityTags.DROMAEOSAURUS_TARGETS)));
    }

"""
    source = replace_coelophysis_extension(source, target_goals, historical_goals, "goal")

    target_retaliation_method = """    public boolean canRetaliateAgainst(Player player) {
        return player.isAlive()
                && !player.isCreative()
                && !player.isSpectator()
                && !this.isBaby()
                && !this.isTame()
                && !this.isPacified();
    }

"""
    source = replace_coelophysis_extension(source, target_retaliation_method, "", "retaliation predicate")

    target_animation_states = """    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isEepy(), tickCount);
        this.eepyAnimationState.animateWhen(this.isEepy(), tickCount);
        this.attack1AnimationState.animateWhen(this.getAttackState() == 1, tickCount);
        this.attack2AnimationState.animateWhen(this.getAttackState() == 2, tickCount);
    }

"""
    historical_animation_states = """    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isEepy(), tickCount);
        this.eepyAnimationState.animateWhen(this.isEepy(), tickCount);
    }

"""
    source = replace_coelophysis_extension(
        source, target_animation_states, historical_animation_states, "animation-state",
    )

    source = source.replace(
        "import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;",
        "import com.barlinc.unusual_prehistory.entity.utils.SmoothAnimationState;",
    )
    source = source.replace(
        "import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;",
        "import com.barlinc.unusual_prehistory.tags.UP2ItemTags;",
    )
    for imported in (
        "import net.minecraft.world.entity.EntityDimensions;\n",
        "import net.minecraft.world.entity.Pose;\n",
        "import net.minecraftforge.common.ForgeMod;\n",
    ):
        if imported not in source:
            raise AssertionError("Coelophysis Forge adapter import is missing.")
        source = source.replace(imported, "", 1)
    step_height = ".add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.6D)"
    if source.count(step_height) != 1:
        raise AssertionError("Coelophysis Forge step-height adapter changed.")
    source = source.replace(step_height, ".add(Attributes.STEP_HEIGHT, 1.2D)", 1)
    eye_height_adapter = """    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 1.1F;
    }

"""
    if source.count(eye_height_adapter) != 1:
        raise AssertionError("Coelophysis Forge eye-height adapter changed.")
    return source.replace(eye_height_adapter, "", 1)


def normalize_coelophysis_model_source(source: str) -> str:
    """Normalize only the approved aggro/attack run-idle base split and two tail-whip overlays."""
    source = source.replace("net.minecraftforge.api.distmarker.", "net.neoforged.api.distmarker.")
    target_base = """        if (entity.isRunning() || entity.getAttackState() != 0) {
            if (entity.isRunning()) {
                this.animateWalk(CoelophysisAnimations.RUN, limbSwing, limbSwingAmount, 1.0F, 2.5F);
            } else {
                this.animateWalk(CoelophysisAnimations.WALK, limbSwing, limbSwingAmount, 1.5F, 2.5F);
            }

            float locomotionWeight = limbSwing != 0.0F ? Mth.clamp(limbSwingAmount * 2.5F, 0.0F, 1.0F) : 0.0F;
            entity.idleAnimationState.animate(this, CoelophysisAnimations.IDLE, ageInTicks, 1.0F - locomotionWeight, 1.0F);
        } else {
            if (entity.isRunning()) {
                this.animateWalk(CoelophysisAnimations.RUN, limbSwing, limbSwingAmount, 1.0F, 2.5F);
            } else {
                this.animateWalk(CoelophysisAnimations.WALK, limbSwing, limbSwingAmount, 1.5F, 2.5F);
            }

			this.animateIdleSmooth(entity.idleAnimationState, CoelophysisAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 2.5F);
        }
"""
    historical_base = """        if (entity.isRunning()) {
            this.animateWalk(CoelophysisAnimations.RUN, limbSwing, limbSwingAmount, 1.0F, 2.5F);
        } else {
            this.animateWalk(CoelophysisAnimations.WALK, limbSwing, limbSwingAmount, 1.5F, 2.5F);
        }

		this.animateIdleSmooth(entity.idleAnimationState, CoelophysisAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 2.5F);
"""
    if source.count(target_base) != 1:
        raise AssertionError("Coelophysis run/idle attack-base adapter changed; review historical parity.")
    source = source.replace(target_base, historical_base, 1)

    for call in (
        """        this.animateSmooth(entity.attack1AnimationState, CoelophysisAnimations.TAIL_WHIP_BLEND1, ageInTicks);
""",
        """        this.animateSmooth(entity.attack2AnimationState, CoelophysisAnimations.TAIL_WHIP_BLEND2, ageInTicks);
""",
    ):
        if source.count(call) != 1:
            raise AssertionError("Coelophysis tail-whip model extension changed; review the historical adapter.")
        source = source.replace(call, "", 1)
    return source

def normalize_coelophysis_renderer_source(source: str) -> str:
    """Remove only the target's sleep-texture/path extension for historical renderer parity."""
    source = source.replace("net.minecraftforge.api.distmarker.", "net.neoforged.api.distmarker.")
    target_base = '    private static final ResourceLocation TEXTURE = UnusualPrehistory2.modPrefix("textures/entity/mob/coelophysis/coelophysis.png");'
    donor_base = '    private static final ResourceLocation TEXTURE = UnusualPrehistory2.modPrefix("textures/entity/mob/coelophysis.png");'
    eepy_texture = '    private static final ResourceLocation TEXTURE_EEPY = UnusualPrehistory2.modPrefix("textures/entity/mob/coelophysis/coelophysis_eepy.png");\n'
    sleep_selector = "return entity.isEepy() ? TEXTURE_EEPY : TEXTURE;"
    if source.count(target_base) != 1 or source.count(eepy_texture) != 1 or source.count(sleep_selector) != 1:
        raise AssertionError("Coelophysis sleep-renderer extension changed; review the historical adapter.")
    source = source.replace(target_base, donor_base, 1)
    source = source.replace(eepy_texture, "", 1)
    source = source.replace(sleep_selector, "return TEXTURE;", 1)
    return source


def normalize_bananogmius_entity_source(source: str) -> str:
    source = source.replace(
        "import net.minecraft.world.level.pathfinder.BlockPathTypes;",
        "import net.minecraft.world.level.pathfinder.PathType;",
    )
    source = source.replace("BlockPathTypes.WATER", "PathType.WATER")
    source = source.replace(
        "import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;",
        "import com.barlinc.unusual_prehistory.entity.utils.SmoothAnimationState;",
    )
    source = source.replace(
        "import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;",
        "import com.barlinc.unusual_prehistory.tags.UP2ItemTags;",
    )
    source = source.replace(
        "import com.barlinc.unusual_prehistory.entity.ai.goals.FollowPrehistoricVariantLeaderGoal;",
        "import com.barlinc.unusual_prehistory.entity.ai.goals.FollowVariantLeaderGoal;",
    )
    source = source.replace(
        "new FollowPrehistoricVariantLeaderGoal(this)",
        "new FollowVariantLeaderGoal(this)",
    )
    source = source.replace(
        "this.getSurfacePathfindingFavor(pos, level)",
        "UP2MobUtils.getSurfacePathfindingFavor(pos, level)",
    )
    for imported in (
        "import net.minecraft.world.entity.EntityDimensions;\n",
        "import net.minecraft.world.entity.Pose;\n",
    ):
        if imported not in source:
            raise AssertionError("Bananogmius eye-height adapter import is missing.")
        source = source.replace(imported, "", 1)
    eye_height_adapter = """    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 0.625F;
    }

"""
    if source.count(eye_height_adapter) != 1:
        raise AssertionError("Bananogmius Forge eye-height adapter changed.")
    return source.replace(eye_height_adapter, "", 1)


def validate_uv_bounds(source: str, atlas_size: tuple[int, int], label: str) -> tuple[int, int]:
    boxes = verify_model_uvs.extract_boxes(source)
    if not boxes:
        raise AssertionError(f"{label}: no addBox() calls could be parsed.")
    width, height = atlas_size
    visible = 0
    for box_index, box in enumerate(boxes, 1):
        for face, (u, v, face_width, face_height, area) in verify_model_uvs.face_uv_rectangles(box).items():
            if area <= 1e-8 or face_width <= 0 or face_height <= 0:
                continue
            visible += 1
            if u < 0 or v < 0 or u + face_width > width or v + face_height > height:
                raise AssertionError(
                    f"{label}: UV outside atlas at box={box_index}, face={face}: "
                    f"({u},{v},{face_width},{face_height}) in {width}x{height}."
                )
    return len(boxes), visible


def discovered_models(root: Path, categories: list[str]) -> set[str]:
    base = root / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob"
    found: set[str] = set()
    for category in categories:
        folder = base / category
        if folder.is_dir():
            found.update(path.relative_to(root).as_posix() for path in folder.rglob("*Model.java"))
    return found


def validate_named_layer(layers: str, events: str, constant: str, layer_id: str, model_class: str, label: str) -> None:
    if not re.search(
        rf"\b{re.escape(constant)}\s*=\s*mainLayer\s*\(\s*\"{re.escape(layer_id)}\"\s*\)",
        layers,
    ):
        raise AssertionError(f"{label}: donor-equivalent ModelLayerLocation is missing or incorrect.")
    if not re.search(
        rf"registerLayerDefinition\s*\(\s*UP2ModelLayers\.{re.escape(constant)}\s*,\s*{re.escape(model_class)}::createBodyLayer\s*\)",
        events,
    ):
        raise AssertionError(f"{label}: model-layer registration is missing or points to another model.")


def normalize_partial_tick_animation_helper(source: str, expected_calls: int, label: str) -> str:
    """Map the Forge helper name back to the donor's partialTicks overload for exact source parity."""
    target_call = "this.animateSmoothWithPartialTicks("
    actual_calls = source.count(target_call)
    if actual_calls != expected_calls:
        raise AssertionError(
            f"{label}: expected {expected_calls} donor-equivalent partial-tick animation calls, "
            f"found {actual_calls}."
        )
    return source.replace(target_call, "this.animateSmooth(")


def normalize_henodus_partial_tick_animation_helper(source: str, label: str) -> str:
    """Normalize only Henodus's two Forge 1.20 partial-tick idle-animation adapter calls."""
    calls = (
        (
            "this.animateIdleSmooth(entity.idleAnimationState, HenodusAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 1.5F);",
            "this.animateIdleSmooth(entity.idleAnimationState, HenodusAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount);",
        ),
        (
            "this.animateIdleSmooth(entity.swimIdleAnimationState, HenodusAnimations.SWIM_IDLE, ageInTicks, partialTicks, limbSwingAmount, 1.5F);",
            "this.animateIdleSmooth(entity.swimIdleAnimationState, HenodusAnimations.SWIM_IDLE, ageInTicks, partialTicks, limbSwingAmount);",
        ),
    )
    if source.count("this.animateIdleSmooth(") != 2:
        raise AssertionError(f"{label}: expected exactly two Henodus idle blend calls.")
    for target_call, donor_call in calls:
        if source.count(target_call) != 1:
            raise AssertionError(f"{label}: missing or altered Henodus partial-tick blend call: {target_call}")
        source = source.replace(target_call, donor_call)
    return source


def validate_additional_historical_model(project_root: Path, historical_root: Path, target_layers: str, target_events: str, donor_layers: str, donor_events: str, model: dict, species_id: str) -> dict:
    label = f"{species_id}/{model['class']}"
    target_source = read_text(project_root / model["target_model"])
    relative_model = Path(model["target_model"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
    historical_prefix = historical_root / "src/main/java/com/barlinc/unusual_prehistory"
    source_source = read_text(historical_prefix / relative_model)
    normalized = target_source.replace("net.minecraftforge.api.distmarker.", "net.neoforged.api.distmarker.")
    if model.get("historical_model_adapter") == "partial_tick_animation_helper":
        normalized = normalize_partial_tick_animation_helper(
            normalized, int(model["partial_tick_animation_calls"]), label
        )
    if normalized != source_source:
        raise AssertionError(f"{label}: target model differs from its pinned historical source.")
    if create_body_layer(target_source) != create_body_layer(source_source):
        raise AssertionError(f"{label}: createBodyLayer() differs from its pinned historical source.")
    atlas_size = verify_model_uvs.texture_size(target_source)
    if not atlas_size or atlas_size != tuple(model["atlas_size"]) or verify_model_uvs.texture_size(source_source) != atlas_size:
        raise AssertionError(f"{label}: target and historical LayerDefinition dimensions differ.")
    model_class = model["class"] + "Model"
    validate_named_layer(target_layers, target_events, model["layer_constant"], model["layer_id"], model_class, f"{label}/target")
    validate_named_layer(donor_layers, donor_events, model["layer_constant"], model["layer_id"], model_class, f"{label}/historical")
    boxes, visible = validate_uv_bounds(target_source, atlas_size, label)
    return {"model": model["target_model"], "layer_size": list(atlas_size), "boxes": boxes, "visible_faces": visible, "matches_pinned_historical_createBodyLayer": True}


def normalize_arthropleura_target_source(source: str, relative_path: str) -> str:
    newline = chr(10)
    source = source.replace("com.barlinc.unusual_prehistory.", "com.barl_inc.unusual_prehistory.")
    source = source.replace("net.minecraftforge.api.distmarker.", "net.neoforged.api.distmarker.")
    source = source.replace(
        "import net.minecraft.world.entity.ai.control.BodyRotationControl;" + newline,
        "",
    )
    source = source.replace(
        "com.barl_inc.unusual_prehistory.registry.tags.UP2ItemTags",
        "com.barl_inc.unusual_prehistory.tags.UP2ItemTags",
    )
    source = source.replace(
        "com.barl_inc.unusual_prehistory.registry.tags.UP2EntityTags",
        "com.barl_inc.unusual_prehistory.tags.UP2EntityTags",
    )
    source = source.replace(
        "com.barl_inc.unusual_prehistory.utils.SmoothAnimationState",
        "com.barl_inc.unusual_prehistory.entity.utils.SmoothAnimationState",
    )
    source = source.replace("getArthropleuraVariant()", "getVariant()")
    source = source.replace("setArthropleuraVariant(", "setVariant(")

    if relative_path.endswith("/Arthropleura.java"):
        egg_hatch_import = "import com.barl_inc.unusual_prehistory.entity.mob.base.EggHatchable;" + newline
        target_hatch_class = "public class Arthropleura extends PrehistoricMob implements ItemSteerable, EggHatchable {"
        donor_hatch_class = "public class Arthropleura extends PrehistoricMob implements ItemSteerable {"
        target_hatch_hook = """    @Override
    public void ensureEggHatchInitialization() {
        if (this.pendingSegmentAmount <= 0 && this.getSegments() <= 0) {
            int segmentAmount = 3 + this.getRandom().nextInt(5);
            this.setVariant(ArthropleuraVariant.byId(this.getRandom().nextInt(ArthropleuraVariant.values().length)));
            this.pendingSegmentAmount = segmentAmount;
        }
    }

"""
        has_hatch_extension = (
            egg_hatch_import in source,
            target_hatch_class in source,
            target_hatch_hook in source,
        )
        if any(has_hatch_extension) and not all(has_hatch_extension):
            raise AssertionError("Arthropleura egg-hatch fallback extension is incomplete.")
        if all(has_hatch_extension):
            if source.count(egg_hatch_import) != 1 or source.count(target_hatch_class) != 1 or source.count(target_hatch_hook) != 1:
                raise AssertionError("Arthropleura egg-hatch fallback extension is duplicated.")
            source = source.replace(egg_hatch_import, "", 1)
            source = source.replace(target_hatch_class, donor_hatch_class, 1)
            source = source.replace(target_hatch_hook, "", 1)

        pending_field = "    private int pendingSegmentAmount;" + newline
        has_pending_field = pending_field in source
        has_added_hook = "public void onAddedToWorld()" in source
        if has_pending_field != has_added_hook:
            raise AssertionError("Arthropleura deferred segment-spawn lifecycle adapter is incomplete.")
        if has_pending_field:
            if source.count(pending_field) != 1:
                raise AssertionError("Arthropleura deferred segment-spawn field is duplicated.")
            source = source.replace(pending_field, "", 1)

            target_added_hook = """    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.level().isClientSide && this.pendingSegmentAmount > 0) {
            int segmentAmount = this.pendingSegmentAmount;
            this.pendingSegmentAmount = 0;
            ArthropleuraPart.createArthropleuraSegments(this, segmentAmount);
        }
    }

"""
            if source.count(target_added_hook) != 1:
                raise AssertionError("Arthropleura add-to-world segment lifecycle adapter changed.")
            source = source.replace(target_added_hook, "", 1)
            if source.count("this.pendingSegmentAmount = segmentAmount;") != 1:
                raise AssertionError("Arthropleura pending segment assignment is missing or duplicated.")
            source = source.replace(
                "this.pendingSegmentAmount = segmentAmount;",
                "ArthropleuraPart.createArthropleuraSegments(this, segmentAmount);",
                1,
            )

        source = source.replace("import net.minecraftforge.common.ForgeMod;" + newline, "")
        source = source.replace(
            ".add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.55D)",
            ".add(Attributes.STEP_HEIGHT, 1.15D)",
        )
        source = source.replace(
            "this.floatWhileRidden(travelVector);",
            "this.floatWhileRidden(this, travelVector);",
        )
        source = source.replace(
            "public class Arthropleura extends PrehistoricMob implements ItemSteerable {",
            "public class Arthropleura extends PrehistoricMob implements ItemSteerable, VariantHolder<Arthropleura.ArthropleuraVariant> {",
        )
        target_get_variant = "    public ArthropleuraVariant getVariant() {"
        donor_get_variant = "    @Override" + newline + "    public ArthropleuraVariant getVariant() {"
        if source.count(target_get_variant) == 1:
            source = source.replace(target_get_variant, donor_get_variant, 1)
        elif source.count(donor_get_variant) != 1:
            raise AssertionError("Arthropleura typed variant getter is missing or duplicated.")

        target_set_variant = "    public void setVariant(ArthropleuraVariant variant) {"
        donor_set_variant = "    @Override" + newline + "    public void setVariant(ArthropleuraVariant variant) {"
        if source.count(target_set_variant) == 1:
            source = source.replace(target_set_variant, donor_set_variant, 1)
        elif source.count(donor_set_variant) != 1:
            raise AssertionError("Arthropleura typed variant setter is missing or duplicated.")

        target_eye_height = (
            "    @Override" + newline
            + "    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {" + newline
            + "        return 0.375F;" + newline
            + "    }" + newline + newline
        )
        donor_eye_height = (
            "    @Override" + newline
            + "    protected float getEyeHeight(Pose pose, EntityDimensions dimensions) {" + newline
            + "        return 0.375F;" + newline
            + "    }" + newline + newline
        )
        if source.count(target_eye_height) == 1:
            source = source.replace(target_eye_height, "", 1)
        elif source.count(donor_eye_height) != 1:
            raise AssertionError("Arthropleura eye-height target adaptation is missing or duplicated.")

        target_collision_adjustments = """    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(1.0F, 2.0F / 3.0F);
    }

    @Override
    public double getPassengersRidingOffset() {
        return super.getPassengersRidingOffset() * 1.5D;
    }

"""
        if source.count(target_collision_adjustments) == 1:
            source = source.replace(target_collision_adjustments, "", 1)
        elif "public EntityDimensions getDimensions(Pose pose)" in source or "public double getPassengersRidingOffset()" in source:
            raise AssertionError("Arthropleura root half-slab collision adapter changed.")

        target_dismount = "return new Vec3(this.getX(), this.getBoundingBox().maxY + 0.1F + (0.25D * this.getScale()), this.getZ());"
        donor_dismount = "return new Vec3(this.getX(), this.getBoundingBox().maxY + 0.1F, this.getZ());"
        if source.count(target_dismount) == 1:
            source = source.replace(target_dismount, donor_dismount, 1)
        elif "0.25D * this.getScale()" in source:
            raise AssertionError("Arthropleura root dismount-height compensation changed.")


        target_travel_ridden = (
            "    protected void travelRidden(Player player, Vec3 travelVector) {" + newline
            + "    }"
        )
        donor_travel_ridden = (
            "    @Override" + newline
            + "    protected void travelRidden(Player player, Vec3 travelVector) {" + newline
            + "    }"
        )
        if source.count(target_travel_ridden) == 1:
            source = source.replace(target_travel_ridden, donor_travel_ridden, 1)
        elif source.count(donor_travel_ridden) != 1:
            raise AssertionError("Arthropleura ridden-travel method is missing or duplicated.")

        food_rules = (
            "    @Override" + newline
            + "    protected boolean usesDonorFoodInteractionRules() {" + newline
            + "        return true;" + newline
            + "    }" + newline + newline
        )
        if source.count(food_rules) == 1:
            source = source.replace(food_rules, "", 1)
        elif "usesDonorFoodInteractionRules()" in source:
            raise AssertionError("Arthropleura donor-food compatibility hook is duplicated.")

        source = source.replace(
            "passenger.level().getRandom().nextDouble()",
            "passenger.getRandom().nextDouble()",
        )
        source = source.replace(
            "SpawnGroupData spawnData, @Nullable CompoundTag compoundTag)",
            "SpawnGroupData spawnData)",
        )
        source = source.replace(
            "super.finalizeSpawn(level, difficulty, spawnType, spawnData, compoundTag)",
            "super.finalizeSpawn(level, difficulty, spawnType, spawnData)",
        )
        target_pushable = """    @Override
    public boolean isPushable() {
        return this.isAlive();
    }"""
        donor_pushable = """    @Override
    public boolean isPushable() {
        return false;
    }"""
        if source.count(target_pushable) == 1:
            source = source.replace(target_pushable, donor_pushable, 1)
        elif source.count(donor_pushable) != 1:
            raise AssertionError("Arthropleura root collision-participation adapter changed.")

        compatibility_blocks = (
            """    @Override
    protected boolean usesDonorSittingSleepDamageRules() {
        return true;
    }

""",
            """    @Override
    protected boolean shouldAutoEatFromMainHand() {
        return false;
    }

""",
            """    @Override
    public float getWalkAnimationSpeed() {
        return this.isBaby() ? 5.0F : 10.0F;
    }

""",
            """    @Override
    public Vec3 getEepyParticleVec() {
        return new Vec3(0.0D, 0.25D, this.getBbWidth()).yRot(-this.yBodyRot * ((float) Math.PI / 180F));
    }

""",
            """    @Override
    protected void clampRotation(LivingEntity livingEntity, float clampRange) {
        livingEntity.setYBodyRot(this.yBodyRot);
    }

""",
            """    @Override
    protected BodyRotationControl createBodyControl() {
        return new ArthropleuraBodyRotationControl(this);
    }

""",
            """    private static class ArthropleuraBodyRotationControl extends BodyRotationControl {

        private final Arthropleura arthropleura;

        public ArthropleuraBodyRotationControl(Arthropleura arthropleura) {
            super(arthropleura);
            this.arthropleura = arthropleura;
        }

        @Override
        public void clientTick() {
            if (!this.arthropleura.refuseToLook()) {
                super.clientTick();
            }
        }
    }

""",
        )
        if any(source.count(block) != 1 for block in compatibility_blocks):
            raise AssertionError("Arthropleura donor-base compatibility hook changed or is missing.")
        for block in compatibility_blocks:
            source = source.replace(block, "", 1)

        target_synced = """    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VARIANT, 0);
        this.entityData.define(BOOST_TIME, 0);
        this.entityData.define(SEGMENTS, 0);
    }"""
        donor_synced = """    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
        builder.define(BOOST_TIME, 0);
        builder.define(SEGMENTS, 0);
    }"""
        if source.count(target_synced) == 1:
            source = source.replace(target_synced, donor_synced, 1)
        elif source.count(donor_synced) != 1:
            raise AssertionError("Arthropleura synced-data target adaptation changed.")

    if relative_path.endswith("/ArthropleuraPart.java"):
        target_index_field = """    private static final EntityDataAccessor<Integer> INDEX = SynchedEntityData.defineId(ArthropleuraPart.class, EntityDataSerializers.INT);

    public boolean renderHurtFlag = false;"""
        donor_index_field = """    private static final EntityDataAccessor<Integer> INDEX = SynchedEntityData.defineId(ArthropleuraPart.class, EntityDataSerializers.INT);

    private double prevHeadSpeed;

    public boolean renderHurtFlag = false;"""
        if source.count(target_index_field) == 1:
            source = source.replace(target_index_field, donor_index_field, 1)
        elif source.count(donor_index_field) != 1 and "private static final EntityDataAccessor<Integer> INDEX =" in source:
            raise AssertionError("ArthropleuraPart speed-history field normalization changed.")

        target_position_method = """    private void tickPartPosition(Entity head, Entity front, Entity back) {
        float scale = head instanceof Arthropleura arthropleura ? arthropleura.getScale() : 1.0F;
        float offset = 1.35F * scale;

        double headSpeed = head.getDeltaMovement().horizontalDistance();
        double speed = Mth.lerp(0.5D, prevHeadSpeed, headSpeed);
        double speedDelta = speed - prevHeadSpeed;
        this.prevHeadSpeed = speed;

        if (this.getBackEntity() == null) {
            offset -= 0.19F * scale;
        }

        float wiggle = 0.0F;
        if (this.isHeadMoving()) {
            float speedScale = (float) Mth.clamp(speedDelta * 6.0D, 0.0D, 1.0D);
            float indexScale = 1.0F + (this.getIndex() * 0.08F);
            offset -= speedScale * 0.25F * scale * indexScale;
            wiggle = 0.07F * (float) Math.sin(head.tickCount * 0.15F - this.getIndex());
        }

        Vec3 target = front.position().add(new Vec3(wiggle, 0, -offset).xRot(-(float)Math.toRadians(front.getXRot())).yRot(-(float)Math.toRadians(front.getYRot())));

        if (head.isInFluidType()) {
            this.setPos(target.x, target.y, target.z);
        } else {
            double currentY = this.getY();
            double targetY = this.calculateSurfaceY(target, head, front, back);
            if (Math.abs(targetY - this.getY()) >= 0.03D) {
                currentY = targetY;
            }
            this.setPos(target.x, currentY, target.z);
        }
        if (!this.level().isClientSide) {
            this.move(MoverType.SELF, this.getDeltaMovement());
        }
    }"""
        donor_position_method = target_position_method.replace("getScale()", "getAgeScale()")
        donor_position_method = donor_position_method.replace(
            "Mth.clamp(speedDelta * 6.0D, 0.0D, 1.0D)",
            "Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)",
        )
        donor_position_method = donor_position_method.replace(
            """        if (!this.level().isClientSide) {
            this.move(MoverType.SELF, this.getDeltaMovement());
        }""",
            "        this.move(MoverType.SELF, this.getDeltaMovement());",
        )
        donor_position_target_api_method = donor_position_method.replace("getAgeScale()", "getScale()")
        if source.count(target_position_method) == 1:
            source = source.replace(target_position_method, donor_position_method, 1)
        elif source.count(donor_position_target_api_method) == 1:
            pass
        elif source.count(donor_position_method) != 1 and "private void tickPartPosition(" in source:
            raise AssertionError("ArthropleuraPart donor movement normalization changed.")

        target_client_reanchor = """\n            if (head != null && front != null) {
                this.tickPartPosition(head, front, back);
            }"""
        if source.count(target_client_reanchor) > 1:
            raise AssertionError("Arthropleura client follower re-anchoring is duplicated.")
        if source.count(target_client_reanchor) == 1:
            source = source.replace(target_client_reanchor, "", 1)

        target_spawn_spacing = """            float scale = arthropleura.getScale();
            float offset = 0.9F * scale;
            Vec3 pos = front.position().add(new Vec3(0.0F, 0.0F, -offset).xRot(-(float) Math.toRadians(front.getXRot())).yRot(-(float) Math.toRadians(front.getYRot())));"""
        donor_spawn_spacing = target_spawn_spacing.replace("getScale()", "getAgeScale()")
        if source.count(target_spawn_spacing) == 1:
            source = source.replace(target_spawn_spacing, donor_spawn_spacing, 1)
        elif source.count(donor_spawn_spacing) != 1 and "public static void createArthropleuraSegments(" in source:
            raise AssertionError("ArthropleuraPart donor initial-spacing normalization changed.")

        source = source.replace("arthropleura.getScale()", "arthropleura.getAgeScale()")
        source = source.replace(
            "return super.getDimensions(pose).scale(scale).scale(1.0F, 2.0F / 3.0F);",
            "return super.getDimensions(pose).scale(scale);",
        )

        target_part_passenger_offset = """    @Override
    public double getPassengersRidingOffset() {
        return super.getPassengersRidingOffset() * 1.5D;
    }

"""
        if source.count(target_part_passenger_offset) == 1:
            source = source.replace(target_part_passenger_offset, "", 1)
        elif "public double getPassengersRidingOffset()" in source:
            raise AssertionError("ArthropleuraPart passenger-height compensation changed.")

        target_part_pushable = """    @Override
    public boolean isPushable() {
        return this.isAlive();
    }"""
        donor_part_pushable = """    @Override
    public boolean isPushable() {
        return false;
    }"""
        if source.count(target_part_pushable) == 1:
            source = source.replace(target_part_pushable, donor_part_pushable, 1)
        elif source.count(donor_part_pushable) != 1:
            raise AssertionError("ArthropleuraPart collision-participation adapter changed.")

        target_first_part_rotation = """                this.tickPartPosition(head, front, back);
                if (this.getIndex() == 0) {
                    this.setXRot(front.getXRot());
                    this.setYRot(front.getYRot());
                } else if (this.isHeadMoving()) {
                    this.tickPartRotation(front, Math.max(0.1F, 0.18F - (this.getIndex() * 0.001F)));
                }"""
        donor_part_rotation = """                this.tickPartPosition(head, front, back);
                if (this.isHeadMoving()) {
                    this.tickPartRotation(front, Math.max(0.1F, 0.18F - (this.getIndex() * 0.001F)));
                }"""
        if source.count(target_first_part_rotation) == 1:
            source = source.replace(target_first_part_rotation, donor_part_rotation, 1)
        elif "this.getIndex() == 0" in source:
            raise AssertionError("Arthropleura first-segment turn adapter changed.")

        target_synced = """    @Override
    protected void defineSynchedData() {
        this.entityData.define(HEAD_ENTITY_UUID, Optional.empty());
        this.entityData.define(HEAD_ENTITY_ID, -1);
        this.entityData.define(FRONT_ENTITY_UUID, Optional.empty());
        this.entityData.define(FRONT_ENTITY_ID, -1);
        this.entityData.define(BACK_ENTITY_UUID, Optional.empty());
        this.entityData.define(BACK_ENTITY_ID, -1);
        this.entityData.define(INDEX, 0);
    }"""
        donor_synced = """    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(HEAD_ENTITY_UUID, Optional.empty());
        builder.define(HEAD_ENTITY_ID, -1);
        builder.define(FRONT_ENTITY_UUID, Optional.empty());
        builder.define(FRONT_ENTITY_ID, -1);
        builder.define(BACK_ENTITY_UUID, Optional.empty());
        builder.define(BACK_ENTITY_ID, -1);
        builder.define(INDEX, 0);
    }"""
        if source.count(target_synced) == 1:
            source = source.replace(target_synced, donor_synced, 1)
        elif source.count(donor_synced) != 1:
            raise AssertionError("ArthropleuraPart synced-data target adaptation changed.")

        target_lerp = "public void lerpTo(double x, double y, double z, float yr, float xr, int steps, boolean teleport)"
        donor_lerp = "public void lerpTo(double x, double y, double z, float yr, float xr, int steps)"
        if source.count(target_lerp) == 1:
            source = source.replace(target_lerp, donor_lerp, 1)
        elif source.count(donor_lerp) != 1:
            raise AssertionError("ArthropleuraPart target lerpTo adaptation changed.")

    if relative_path.endswith("/ArthropleuraBodyModel.java") or relative_path.endswith("/ArthropleuraTailModel.java"):
        rotation_fields = """    private float rotationX;
    private float rotationY;

"""
        rotation_setters = (
            """    public void setBodyRotation(float rotationX, float rotationY) {
        this.rotationX = rotationX;
        this.rotationY = rotationY;
    }

""",
            """\tpublic void setBodyRotation(float rotationX, float rotationY) {
        this.rotationX = rotationX;
        this.rotationY = rotationY;
    }

""",
        )
        target_look = """        rotation_control.yRot += this.rotationY * ((float) Math.PI / 180F);
        rotation_control.xRot += this.rotationX * ((float) Math.PI / 180F);"""
        donor_look = "        this.look(rotation_control, rotationY, rotationX, 1.0F, 1.0F);"
        setter_count = sum(source.count(setter) for setter in rotation_setters)
        if source.count(rotation_fields) == 1 and setter_count == 1 and source.count(target_look) == 1:
            source = source.replace(rotation_fields, "", 1)
            for setter in rotation_setters:
                if source.count(setter) == 1:
                    source = source.replace(setter, "", 1)
                    break
            source = source.replace(target_look, donor_look, 1)
        elif source.count(donor_look) != 1:
            raise AssertionError("Arthropleura part-model Forge rotation adapters changed.")

    if relative_path.endswith("/ArthropleuraPartRenderer.java"):
        target_rotation = """        if (this.model == this.tailModel) {
            this.tailModel.setBodyRotation(bodyRotationX, bodyRotationY);
        } else {
            this.bodyModel.setBodyRotation(bodyRotationX, bodyRotationY);
        }"""
        donor_rotation = "        this.model.setBodyRotation(bodyRotationX, bodyRotationY);"
        if source.count(target_rotation) == 1:
            source = source.replace(target_rotation, donor_rotation, 1)
        elif source.count(donor_rotation) != 1:
            raise AssertionError("Arthropleura multipart renderer rotation dispatch changed.")

        target_render = "this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, i, 1.0F, 1.0F, 1.0F, 1.0F)"
        donor_render = "this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, i, -1)"
        if source.count(target_render) == 1:
            source = source.replace(target_render, donor_render, 1)
        elif source.count(donor_render) != 1:
            raise AssertionError("Arthropleura multipart renderer Forge render overload changed.")

    return source


def validate_arthropleura_donor_segment_spacing(part_source: str) -> None:
    expected_position_method = """    private void tickPartPosition(Entity head, Entity front, Entity back) {
        float scale = head instanceof Arthropleura arthropleura ? arthropleura.getScale() : 1.0F;
        float offset = 1.35F * scale;

        double headSpeed = head.getDeltaMovement().horizontalDistance();
        double speed = Mth.lerp(0.5D, prevHeadSpeed, headSpeed);
        double speedDelta = speed - prevHeadSpeed;
        this.prevHeadSpeed = speed;

        if (this.getBackEntity() == null) {
            offset -= 0.19F * scale;
        }

        float wiggle = 0.0F;
        if (this.isHeadMoving()) {
            float speedScale = (float) Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D);
            float indexScale = 1.0F + (this.getIndex() * 0.08F);
            offset -= speedScale * 0.25F * scale * indexScale;
            wiggle = 0.07F * (float) Math.sin(head.tickCount * 0.15F - this.getIndex());
        }

        Vec3 target = front.position().add(new Vec3(wiggle, 0, -offset).xRot(-(float)Math.toRadians(front.getXRot())).yRot(-(float)Math.toRadians(front.getYRot())));

        if (head.isInFluidType()) {
            this.setPos(target.x, target.y, target.z);
        } else {
            double currentY = this.getY();
            double targetY = this.calculateSurfaceY(target, head, front, back);
            if (Math.abs(targetY - this.getY()) >= 0.03D) {
                currentY = targetY;
            }
            this.setPos(target.x, currentY, target.z);
        }
        this.move(MoverType.SELF, this.getDeltaMovement());
    }"""
    expected_spawn_spacing = """            float scale = arthropleura.getScale();
            float offset = 0.9F * scale;
            Vec3 pos = front.position().add(new Vec3(0.0F, 0.0F, -offset).xRot(-(float) Math.toRadians(front.getXRot())).yRot(-(float) Math.toRadians(front.getYRot())));"""
    if part_source.count(expected_position_method) != 1:
        raise AssertionError("ArthropleuraPart movement must preserve the donor's smoothed-speed, index-based offset and donor deceleration response.")
    if part_source.count(expected_spawn_spacing) != 1:
        raise AssertionError("ArthropleuraPart must create each segment at the donor's 0.9x-scaled initial offset.")
    if "private double prevHeadSpeed;" not in part_source:
        raise AssertionError("ArthropleuraPart is missing the donor's per-segment speed history.")
    tick_method = extract_braced_declaration(part_source, "public void tick()")
    client_tick = tick_method.split("if (this.level().isClientSide) {", 1)[1].split("\n        }\n        else", 1)[0]
    if "this.reapplyPosition();" not in client_tick or "tickPartPosition" in client_tick:
        raise AssertionError("Arthropleura client segments must use donor per-entity interpolation without local re-anchoring.")
    if part_source.count("this.move(MoverType.SELF, this.getDeltaMovement());") != 1:
        raise AssertionError("Arthropleura follower must apply the donor movement call exactly once.")
    for token in ("Mth.lerp(0.5D, prevHeadSpeed, headSpeed)", "speedDelta * 6.0D", "Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)", "1.0F + (this.getIndex() * 0.08F)", "offset -= speedScale * 0.25F * scale * indexScale"):
        if token not in part_source:
            raise AssertionError(f"ArthropleuraPart donor spacing term is missing: {token}")
    if "localOffset.normalize()" in part_source:
        raise AssertionError("ArthropleuraPart contains the removed fixed-spacing correction.")


def validate_arthropleura_build79_runtime_baseline(root_source: str, part_source: str) -> None:
    root_pushable_count = len(re.findall(
        r"@Override\s+public boolean isPushable\(\)\s*\{\s*return false;\s*\}",
        root_source,
    ))
    part_pushable_count = len(re.findall(
        r"@Override\s+public boolean isPushable\(\)\s*\{\s*return false;\s*\}",
        part_source,
    ))
    donor_part_follow = """                this.tickPartPosition(head, front, back);
                if (this.isHeadMoving()) {
                    this.tickPartRotation(front, Math.max(0.1F, 0.18F - (this.getIndex() * 0.001F)));
                }"""
    donor_dismount = "return new Vec3(this.getX(), this.getBoundingBox().maxY + 0.1F, this.getZ());"

    if root_pushable_count != 1 or donor_dismount not in root_source:
        raise AssertionError("Arthropleura root no longer matches the Build #79 collision/dismount baseline.")
    if "public EntityDimensions getDimensions(Pose pose)" in root_source:
        raise AssertionError("Arthropleura root has a non-donor collision-dimensions override.")
    if "public double getPassengersRidingOffset()" in root_source:
        raise AssertionError("Arthropleura root has a non-donor passenger-height override.")
    if "2.0F / 3.0F" in root_source or "0.25D * this.getScale()" in root_source:
        raise AssertionError("Arthropleura root contains the removed hitbox/rider-height scaling.")

    if part_pushable_count != 1 or "return super.getDimensions(pose).scale(scale);" not in part_source:
        raise AssertionError("ArthropleuraPart no longer uses the Build #79 segment dimensions/collision baseline.")
    if "scale(1.0F, 2.0F / 3.0F)" in part_source:
        raise AssertionError("ArthropleuraPart contains the removed vertical hitbox scaling.")
    if "public double getPassengersRidingOffset()" in part_source:
        raise AssertionError("ArthropleuraPart has a non-donor passenger-height override.")
    if any(fragment in part_source for fragment in ("if (this.getIndex() == 0)", "this.setXRot(front.getXRot());", "this.setYRot(front.getYRot());")):
        raise AssertionError("ArthropleuraPart contains the removed first-segment rotation lock.")
    if donor_part_follow not in part_source:
        raise AssertionError("ArthropleuraPart no longer uses the donor's smooth segment-following rotation.")


def validate_arthropleura_source_parity(project_root: Path, donor_root: Path) -> list[dict]:
    relative_paths = [
        "entity/mob/paleozoic/Arthropleura.java",
        "entity/mob/paleozoic/ArthropleuraPart.java",
        "client/models/entity/mob/paleozoic/ArthropleuraHeadModel.java",
        "client/models/entity/mob/paleozoic/ArthropleuraBodyModel.java",
        "client/models/entity/mob/paleozoic/ArthropleuraTailModel.java",
        "client/animations/entity/mob/paleozoic/ArthropleuraAnimations.java",
        "client/renderer/entity/mob/paleozoic/ArthropleuraRenderer.java",
        "client/renderer/entity/mob/paleozoic/ArthropleuraPartRenderer.java",
        "client/renderer/entity/mob/paleozoic/layers/ArthropleuraRiderLayer.java",
        "entity/utils/SaddlelessItemBasedSteering.java",
    ]
    target_prefix = project_root / "src/main/java/com/barlinc/unusual_prehistory"
    donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"

    target_root = read_text(target_prefix / relative_paths[0])
    required_root_fragments = (
        "protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions)",
        "return 0.375F;",
        "this.floatWhileRidden(travelVector);",
        "protected boolean usesDonorFoodInteractionRules()",
        "protected boolean usesDonorSittingSleepDamageRules()",
        "protected boolean shouldAutoEatFromMainHand()",
        "public float getWalkAnimationSpeed()",
        "public Vec3 getEepyParticleVec()",
        "protected void clampRotation(LivingEntity livingEntity, float clampRange)",
        "protected BodyRotationControl createBodyControl()",
        "private static class ArthropleuraBodyRotationControl extends BodyRotationControl",
        "public ArthropleuraVariant getArthropleuraVariant()",
        "public void setArthropleuraVariant(ArthropleuraVariant variant)",
        "public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag compoundTag)",
    )
    if any(fragment not in target_root for fragment in required_root_fragments):
        raise AssertionError("Arthropleura Forge 1.20.1 root-entity compatibility adapters are incomplete.")

    target_part = read_text(target_prefix / relative_paths[1])
    validate_arthropleura_donor_segment_spacing(target_part)
    validate_arthropleura_build79_runtime_baseline(target_root, target_part)
    if "arthropleura.getScale()" not in target_part or "arthropleura.getAgeScale()" in target_part:
        raise AssertionError("ArthropleuraPart must use the target 1.20.1 living scale API.")
    if "public void lerpTo(double x, double y, double z, float yr, float xr, int steps, boolean teleport)" not in target_part:
        raise AssertionError("ArthropleuraPart Forge 1.20.1 interpolation signature is missing.")

    target_body_model = read_text(target_prefix / relative_paths[3])
    target_tail_model = read_text(target_prefix / relative_paths[4])
    for model_source in (target_body_model, target_tail_model):
        if "private float rotationX;" not in model_source or "private float rotationY;" not in model_source:
            raise AssertionError("Arthropleura segment model lost its species-local rotation state.")
        if "public void setBodyRotation(float rotationX, float rotationY)" not in model_source:
            raise AssertionError("Arthropleura segment model rotation setter is missing.")
    target_part_renderer = read_text(target_prefix / relative_paths[7])
    if "this.tailModel.setBodyRotation(bodyRotationX, bodyRotationY)" not in target_part_renderer or "this.bodyModel.setBodyRotation(bodyRotationX, bodyRotationY)" not in target_part_renderer:
        raise AssertionError("Arthropleura multipart renderer no longer dispatches rotation to the matching segment model.")
    if "packedLight, i, 1.0F, 1.0F, 1.0F, 1.0F" not in target_part_renderer:
        raise AssertionError("Arthropleura multipart renderer is missing the Forge 1.20.1 render overload.")

    reports = []
    for relative in relative_paths:
        target_source = read_text(target_prefix / relative)
        donor_source = read_text(donor_prefix / relative)
        normalized = normalize_arthropleura_target_source(target_source, relative)
        if normalized != donor_source:
            target_lines = normalized.splitlines()
            donor_lines = donor_source.splitlines()
            first = next(
                (index for index, pair in enumerate(zip(target_lines, donor_lines), 1) if pair[0] != pair[1]),
                min(len(target_lines), len(donor_lines)) + 1,
            )
            raise AssertionError(
                f"Arthropleura donor parity failed for {relative} at normalized line {first} "
                f"(target lines={len(target_lines)}, donor lines={len(donor_lines)})."
            )
        approved_adjustments = []
        reports.append({
            "source": relative,
            "matches_pinned_donor_after_1_20_1_api_normalization": True,
            "matches_build_79_runtime_baseline": relative == "entity/mob/paleozoic/Arthropleura.java",
            "approved_up3_gameplay_adjustments": approved_adjustments,
        })
    return reports


def validate_arthropleura_content(project_root: Path, donor_root: Path) -> dict:
    target_prefix = project_root / "src/main/java/com/barlinc/unusual_prehistory"
    donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"

    target_items = read_text(target_prefix / "registry/UP2Items.java")
    donor_items = read_text(donor_prefix / "registry/UP2Items.java")
    for source, label in ((target_items, "target"), (donor_items, "pinned donor")):
        required = (
            'ARTHROPLEURA_SPAWN_EGG = registerSpawnEggItem("arthropleura"',
            'FORCIPULE_FOSSIL = registerFossilItem("forcipule")',
            'BROWN_MUSHROOM_ON_A_STICK',
        )
        if any(token not in source for token in required):
            raise AssertionError(f"Arthropleura {label} item registrations are incomplete.")
    if 'registerItemNoLang("brown_mushroom_on_a_stick"' not in target_items or 'registerItemNoLang("brown_mushroom_on_a_stick"' not in donor_items:
        raise AssertionError("Arthropleura Brown Mushroom on a Stick must preserve the donor no-lang registration.")

    target_item_tags = read_text(target_prefix / "registry/tags/UP2ItemTags.java")
    target_item_provider = read_text(target_prefix / "datagen/UP2ItemTagProvider.java")
    donor_item_tags = read_text(donor_prefix / "tags/UP2ItemTags.java")
    donor_item_provider = read_text(donor_prefix / "datagen/server/UP2ItemTagProvider.java")
    for source, label in ((target_item_tags, "target"), (donor_item_tags, "pinned donor")):
        for token in ("DIET_DETRITIVORE", "TEMPTS_ARTHROPLEURA", "ARTHROPLEURA_RECIPE_MAPPINGS"):
            if token not in source:
                raise AssertionError(f"Arthropleura {label} item tag {token} is missing.")
    for source, label in ((target_item_provider, "target"), (donor_item_provider, "pinned donor")):
        required = (
            "DIET_DETRITIVORE",
            "TEMPTS_ARTHROPLEURA",
            "ARTHROPLEURA_RECIPE_MAPPINGS",
            "PALEOZOIC_FOSSILS",
            "FORCIPULE_FOSSIL.get()",
            "BROWN_MUSHROOM_ON_A_STICK.get()",
            "ARTHROPLEURA_SPAWN_EGG.get()",
            "ItemTags.DIRT",
            "Tags.Items.MUSHROOMS",
        )
        if any(token not in source for token in required):
            raise AssertionError(f"Arthropleura {label} item tag data is incomplete.")

    target_entity_tags = read_text(target_prefix / "registry/tags/UP2EntityTags.java")
    target_entity_provider = read_text(target_prefix / "datagen/UP2EntityTagProvider.java")
    donor_entity_tags = read_text(donor_prefix / "tags/UP2EntityTags.java")
    donor_entity_provider = read_text(donor_prefix / "datagen/server/UP2EntityTagProvider.java")
    for source, label in ((target_entity_tags, "target"), (donor_entity_tags, "pinned donor")):
        for token in ("ARTHROPLEURA_CANT_CARRY", "ARTHROPLEURA_CAN_CARRY"):
            if token not in source:
                raise AssertionError(f"Arthropleura {label} entity tag {token} is missing.")
    for source, label in ((target_entity_provider, "target"), (donor_entity_provider, "pinned donor")):
        if "ARTHROPLEURA_CANT_CARRY" not in source or "ARTHROPLEURA.get()" not in source or "ARTHROPLEURA_PART.get()" not in source:
            raise AssertionError(f"Arthropleura {label} carry-exclusion data is incomplete.")
        if "PALEOZOIC_MOBS" not in source or "ARTHROPLEURA.get()" not in source:
            raise AssertionError(f"Arthropleura {label} Paleozoic mob tag is missing.")

    target_items_model = read_text(target_prefix / "datagen/UP2ItemModelProvider.java")
    if "handheldRodItem(BROWN_MUSHROOM_ON_A_STICK)" not in target_items_model or "item(FORCIPULE_FOSSIL)" not in target_items_model or "item(UP2Blocks.ARTHROPLEURA_EGGS)" not in target_items_model:
        raise AssertionError("Arthropleura item model generation is incomplete.")

    target_tab = read_text(project_root / "src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java")
    for token in ("ARTHROPLEURA_SPAWN_EGG.get()", "FORCIPULE_FOSSIL.get()", "BROWN_MUSHROOM_ON_A_STICK.get()", "ARTHROPLEURA_EGGS.get()"):
        if token not in target_tab:
            raise AssertionError(f"Arthropleura creative-tab entry {token} is missing.")

    target_sound_events = read_text(target_prefix / "registry/UP2SoundEvents.java")
    target_sound_defs = read_text(target_prefix / "datagen/UP2SoundDefinitionsProvider.java")
    for token in ("ARTHROPLEURA_HURT", "ARTHROPLEURA_DEATH", "ARTHROPLEURA_IDLE", "ARTHROPLEURA_STEP"):
        if token not in target_sound_events or token not in target_sound_defs:
            raise AssertionError(f"Arthropleura sound event {token} is missing.")
    for sound_name in ("death1", "hurt1", "hurt2", "hurt3", "idle1", "idle2", "idle3", "idle4"):
        if f"entity/mob/arthropleura/{sound_name}" not in target_sound_defs:
            raise AssertionError(f"Arthropleura sound definition {sound_name} is missing.")

    entry_path = project_root / "src/main/resources/assets/unusual_prehistory/patchouli_books/paleopedia/en_us/entries/mobs/arthropleura.json"
    entry_source = read_text(entry_path)
    entry = json.loads(entry_source)
    target_blocks = read_text(target_prefix / "registry/UP2Blocks.java")
    target_block_tags = read_text(target_prefix / "registry/tags/UP2BlockTags.java")
    target_block_tag_provider = read_text(target_prefix / "datagen/UP2BlockTagProvider.java")
    target_item_provider = read_text(target_prefix / "datagen/UP2ItemTagProvider.java")
    target_item_model = read_text(target_prefix / "datagen/UP2ItemModelProvider.java")
    target_recipes = read_text(target_prefix / "datagen/UP2RecipeProvider.java")
    target_advancements = read_text(target_prefix / "datagen/UP2AdvancementProvider.java")
    target_language = read_text(target_prefix / "datagen/UP2LanguageProvider.java")
    target_egg_block = read_text(target_prefix / "blocks/egg/ArthropleuraEggBlock.java")
    target_blockstate = read_text(project_root / "src/main/resources/assets/unusual_prehistory/blockstates/arthropleura_eggs.json")
    target_egg_model = read_text(project_root / "src/main/resources/assets/unusual_prehistory/models/block/arthropleura_eggs.json")

    if not any(page.get("type") == "unusual_prehistory:mob_entry_1" for page in entry.get("pages", [])):
        raise AssertionError("Arthropleura Paleopedia identification page is missing.")
    if not any(page.get("type") == "unusual_prehistory:mob_entry_2" for page in entry.get("pages", [])):
        raise AssertionError("Arthropleura Paleopedia must use the standard mob_entry_2 page template.")
    if entry.get("advancement") != "unusual_prehistory:revive_arthropleura":
        raise AssertionError("Arthropleura Paleopedia entry must link to its revival advancement.")
    if '"egg_item": "unusual_prehistory:arthropleura_eggs"' not in entry_source:
        raise AssertionError("Arthropleura egg item is missing from the Paleopedia.")
    if "unusual_prehistory:forcipule_fossil" not in entry_source or "unusual_prehistory:brown_mushroom_on_a_stick" not in entry_source:
        raise AssertionError("Arthropleura Paleopedia fossil/control features are missing.")

    if 'ARTHROPLEURA_EGGS = registerEggBlock("arthropleura_eggs"' not in target_blocks:
        raise AssertionError("UP3 Arthropleura ground egg block is not registered.")
    if "ARTHROPLEURA_EGGS.get().asItem()" not in target_item_provider:
        raise AssertionError("Arthropleura eggs are missing from the item/egg tags.")
    if "ARTHROPLEURA_EGG_PLANTABLE_ON" not in target_block_tags or "ARTHROPLEURA_EGG_PLANTABLE_ON" not in target_block_tag_provider:
        raise AssertionError("Arthropleura egg support whitelist is not registered.")
    support_start = target_block_tag_provider.find("this.tag(UP2BlockTags.ARTHROPLEURA_EGG_PLANTABLE_ON)")
    support_end = target_block_tag_provider.find(");", support_start)
    if support_start < 0 or support_end < 0:
        raise AssertionError("Arthropleura egg support whitelist is malformed.")
    support_definition = target_block_tag_provider[support_start:support_end]
    for token in ("BlockTags.DIRT", "Blocks.PODZOL", "Blocks.GRASS_BLOCK", "Blocks.MOSS_BLOCK", "Blocks.MUD", "MOSSY_DIRT.get()"):
        if token not in support_definition:
            raise AssertionError(f"Arthropleura egg support block {token} is missing.")
    if "Blocks.STONE" in support_definition or "Blocks.COBBLESTONE" in support_definition:
        raise AssertionError("Stone-like blocks must not be valid Arthropleura egg supports.")

    if "level.scheduleTick(pos, this" not in target_egg_block or "8000" not in target_egg_block or "4000" not in target_egg_block:
        raise AssertionError("Arthropleura egg must schedule all three hatch phases at normal/accelerated speed.")
    if "item(UP2Blocks.ARTHROPLEURA_EGGS)" not in target_item_model:
        raise AssertionError("Arthropleura egg item model is missing.")
    for state in ('"hatch=0"', '"hatch=1"', '"hatch=2"'):
        if state not in target_blockstate:
            raise AssertionError(f"Arthropleura egg blockstate {state} is missing.")
    if "unusual_prehistory:block/arthropleura_eggs" not in target_egg_model:
        raise AssertionError("Arthropleura egg block model texture is missing.")
    if "FORCIPULE_FOSSIL.get(), ARTHROPLEURA_EGGS.get().asItem()" not in target_recipes:
        raise AssertionError("Forcipule Fossil to Arthropleura egg Transmogrifier recipe is missing.")
    if 'reviveMobAdvancement("revive_arthropleura"' not in target_advancements:
        raise AssertionError("Arthropleura revival advancement is missing.")
    if 'this.addItem(UP2Items.BROWN_MUSHROOM_ON_A_STICK, "Brown Mushroom on a Stick")' not in target_language:
        raise AssertionError("Brown Mushroom on a Stick display translation is missing.")

    return {
        "spawn_egg": True,
        "forcipule_fossil": True,
        "brown_mushroom_on_a_stick": True,
        "diet_and_tempt_tags": True,
        "carry_tags": True,
        "paleozoic_entity_tag": True,
        "item_models_and_creative_tab": True,
        "sound_sets": 8,
        "paleopedia": True,
        "donor_egg_boundary": "pinned UP2 donor contains no registered Arthropleura egg block/item; UP3 egg is an explicit target-only extension",
        "target_egg_extension": True,
        "forcipule_transmogrifier_recipe": True,
    }


def validate_multipart_species(project_root: Path, donor_root: Path, entry: dict) -> dict:
    label = f"{entry['id']}/multipart"
    target_prefix = project_root / "src/main/java/com/barlinc/unusual_prehistory"
    donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"
    target_layers = read_text(target_prefix / "registry/UP2ModelLayers.java")
    target_events = read_text(target_prefix / "events/ClientModEvents.java")
    donor_layers = read_text(donor_prefix / "registry/UP2ModelLayers.java")
    donor_events = read_text(donor_prefix / "events/ClientModEvents.java")
    models = [{
        "class": "ArthropleuraHead",
        "target_model": entry["root_model"],
        "layer_constant": entry["root_layer_constant"],
        "layer_id": entry["root_layer_id"],
    }, *entry["part_models"]]

    source_parity_reports = validate_arthropleura_source_parity(project_root, donor_root)
    content_report = validate_arthropleura_content(project_root, donor_root)

    model_reports = []
    for model in models:
        relative_model = Path(model["target_model"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
        target_source = read_text(project_root / model["target_model"])
        donor_source = read_text(donor_prefix / relative_model)
        if create_body_layer(target_source) != create_body_layer(donor_source):
            raise AssertionError(f"{label}/{model['class']}: createBodyLayer() differs from pinned donor.")
        atlas_size = verify_model_uvs.texture_size(target_source)
        if not atlas_size or verify_model_uvs.texture_size(donor_source) != atlas_size:
            raise AssertionError(f"{label}/{model['class']}: target and donor LayerDefinition dimensions differ.")
        boxes, visible = validate_uv_bounds(target_source, atlas_size, f"{label}/{model['class']}")
        validate_named_layer(target_layers, target_events, model["layer_constant"], model["layer_id"], model["class"] + "Model", f"{label}/{model['class']}/target")
        validate_named_layer(donor_layers, donor_events, model["layer_constant"], model["layer_id"], model["class"] + "Model", f"{label}/{model['class']}/donor")
        model_reports.append({
            "model": model["target_model"],
            "layer_size": list(atlas_size),
            "boxes": boxes,
            "visible_faces": visible,
            "matches_pinned_donor_createBodyLayer": True,
        })

    root_renderer = read_text(project_root / entry["root_renderer"])
    part_renderer = read_text(project_root / entry["part_renderer"])
    donor_root_renderer = read_text(donor_prefix / Path(entry["root_renderer"]).relative_to("src/main/java/com/barlinc/unusual_prehistory"))
    donor_part_renderer = read_text(donor_prefix / Path(entry["part_renderer"]).relative_to("src/main/java/com/barlinc/unusual_prehistory"))

    for renderer, label_suffix in ((root_renderer, "target root"), (donor_root_renderer, "donor root")):
        if not re.search(r"MobRenderer\s*<\s*Arthropleura\s*,\s*ArthropleuraHeadModel\s*>", renderer):
            raise AssertionError(f"{label}/{label_suffix}: root entity/model renderer type mismatch.")
        if "this.addLayer(new ArthropleuraRiderLayer(this));" not in renderer:
            raise AssertionError(f"{label}/{label_suffix}: rider layer is not attached.")
        if "textures/entity/mob/arthropleura/" not in renderer or "variant.name().toLowerCase(Locale.ROOT)" not in renderer:
            raise AssertionError(f"{label}/{label_suffix}: root renderer no longer resolves variant textures.")

    for layer_constant in ("ARTHROPLEURA_BODY", "ARTHROPLEURA_TAIL"):
        if not re.search(rf"context\.bakeLayer\s*\(\s*UP2ModelLayers\.{layer_constant}\s*\)", part_renderer):
            raise AssertionError(f"{label}/target part: multipart model layer {layer_constant} is not baked.")
        if not re.search(rf"context\.bakeLayer\s*\(\s*UP2ModelLayers\.{layer_constant}\s*\)", donor_part_renderer):
            raise AssertionError(f"{label}/donor part: multipart model layer {layer_constant} is not baked.")

    target_rider = read_text(target_prefix / "client/renderer/entity/mob/paleozoic/layers/ArthropleuraRiderLayer.java")
    donor_rider = read_text(donor_prefix / "client/renderer/entity/mob/paleozoic/layers/ArthropleuraRiderLayer.java")
    for rider_source, rider_label in ((target_rider, "target"), (donor_rider, "donor")):
        if not re.search(r"class\s+ArthropleuraRiderLayer\s+extends\s+RiderLayer\s*<\s*Arthropleura\s*,\s*ArthropleuraHeadModel\s*>", rider_source):
            raise AssertionError(f"{label}/{rider_label}: rider layer does not use the correct root entity/model pair.")

    for renderer, label_suffix in ((part_renderer, "target part"), (donor_part_renderer, "donor part")):
        if not re.search(r"EntityRenderer\s*<\s*ArthropleuraPart\s*>", renderer):
            raise AssertionError(f"{label}/{label_suffix}: multipart renderer entity type mismatch.")
        if "entity.getBackEntity() == null ? tailModel : bodyModel" not in renderer:
            raise AssertionError(f"{label}/{label_suffix}: tail/body renderer selection changed.")
        if "textures/entity/mob/arthropleura/" not in renderer or "variant.name().toLowerCase(Locale.ROOT)" not in renderer:
            raise AssertionError(f"{label}/{label_suffix}: segment renderer no longer resolves variant textures.")

    for events, label_suffix in ((target_events, "target"), (donor_events, "donor")):
        if not re.search(r"registerEntityRenderer\s*\(\s*UP2Entities\.ARTHROPLEURA\.get\(\)\s*,\s*ArthropleuraRenderer::new\s*\)", events):
            raise AssertionError(f"{label}/{label_suffix}: root renderer registration is missing.")
        if not re.search(r"registerEntityRenderer\s*\(\s*UP2Entities\.ARTHROPLEURA_PART\.get\(\)\s*,\s*ArthropleuraPartRenderer::new\s*\)", events):
            raise AssertionError(f"{label}/{label_suffix}: multipart renderer registration is missing.")

    target_entities = read_text(target_prefix / "registry/UP2Entities.java")
    donor_entities = read_text(donor_prefix / "registry/UP2Entities.java")
    if 'registerLivingEntity("arthropleura"' not in target_entities:
        raise AssertionError(f"{label}: target root Arthropleura entity type is not registered.")
    if 'registerEntity("arthropleura"' not in donor_entities:
        raise AssertionError(f"{label}: pinned donor root Arthropleura entity type is not registered.")
    if "ARTHROPLEURA_PART" not in target_entities or "ARTHROPLEURA_PART" not in donor_entities:
        raise AssertionError(f"{label}: ArthropleuraPart type registration is missing.")

    attributes = read_text(target_prefix / "events/ModEvents.java")
    if "event.put(UP2Entities.ARTHROPLEURA.get(), Arthropleura.createAttributes().build())" not in attributes:
        raise AssertionError(f"{label}: root attributes are not registered.")

    asset_reports = []
    for asset in entry["variant_textures"]:
        asset_reports.append(validate_asset(
            project_root, donor_root, Path("/unused-independent-root"),
            {"target_path": asset["target_path"], "source_path": asset["source_path"], "source": "donor"},
            (128, 128), f"{label}/variant/{Path(asset['target_path']).stem}"
        ))

    return {
        "id": entry["id"],
        "multipart": True,
        "source_parity": source_parity_reports,
        "content": content_report,
        "models": model_reports,
        "root_renderer": entry["root_renderer"],
        "part_renderer": entry["part_renderer"],
        "variant_assets": asset_reports,
        "matches_pinned_donor_model_layers": True,
    }


def extract_braced_declaration(source: str, marker: str) -> str:
    start = source.find(marker)
    if start < 0:
        raise AssertionError(f"Missing donor declaration: {marker}")
    opening = source.find("{", start)
    if opening < 0:
        raise AssertionError(f"Missing declaration body: {marker}")
    depth = 1
    index = opening + 1
    while index < len(source) and depth:
        if source[index] == "{":
            depth += 1
        elif source[index] == "}":
            depth -= 1
        index += 1
    if depth:
        raise AssertionError(f"Unbalanced declaration body: {marker}")
    return source[start:index]



def validate_historical_model(project_root: Path, target_layers: str, target_events: str, entry: dict) -> dict:
    label = f"{entry['id']}/{entry['class']}/historical"
    target_model = read_text(project_root / entry["target_model"])
    target_renderer = read_text(project_root / entry["target_renderer"])
    layer_source = read_text(project_root / entry["glow_layer"])
    atlas_size = verify_model_uvs.texture_size(target_model)
    expected_size = tuple(entry["atlas_size"])
    if atlas_size != expected_size:
        raise AssertionError(f"{label}: expected atlas {expected_size}, found {atlas_size}.")
    validate_named_layer(
        target_layers,
        target_events,
        entry["layer_constant"],
        entry["layer_name"],
        f"{entry['class']}Model",
        label,
    )
    validate_renderer(target_renderer, entry, label, "target_renderer_mode")
    layer_class = entry["glow_layer"].split("/")[-1].removesuffix(".java")
    if not re.search(
        rf"\bthis\s*\.\s*addLayer\s*\(\s*new\s+{re.escape(layer_class)}\s*\(\s*this\s*\)\s*\)\s*;",
        target_renderer,
    ):
        raise AssertionError(f"{label}: emissive eye layer is not attached to the renderer.")
    if "RenderType.entityTranslucentEmissive" not in layer_source:
        raise AssertionError(f"{label}: glow layer no longer uses emissive translucent rendering.")
    if f"textures/{entry['glow_texture']}.png" not in layer_source:
        raise AssertionError(f"{label}: glow texture path differs from the manifest.")
    if "AnurognathusAnimations.IDLE_YAWN_BLEND" not in target_model:
        raise AssertionError(f"{label}: YAWN animation is not wired into the model.")
    if "AnurognathusAnimations.BITE_BLEND" not in target_model:
        raise AssertionError(f"{label}: defensive bite animation is not wired into the model.")

    texture_root = project_root / "src/main/resources/assets/unusual_prehistory/textures"
    checked_textures = []
    for variant in entry["variants"]:
        variant_name = "grass" if variant == entry["id"] else variant
        variant_path = (
            project_root
            / "src/main/resources/data/unusual_prehistory/unusual_prehistory/mob_variant"
            / entry["id"]
            / f"{variant}.json"
        )
        variant_data = json.loads(read_text(variant_path))
        expected_texture = f"unusual_prehistory:{entry['texture_directory']}/{variant_name}"
        if variant_data.get("texture") != expected_texture:
            raise AssertionError(f"{label}: variant {variant} references the wrong texture.")
        texture_path = texture_root / entry["texture_directory"] / f"{variant_name}.png"
        with Image.open(texture_path) as image:
            if image.size != atlas_size:
                raise AssertionError(f"{label}: texture {texture_path} has size {image.size}, expected {atlas_size}.")
        checked_textures.append(texture_path.relative_to(project_root).as_posix())

    glow_path = texture_root / f"{entry['glow_texture']}.png"
    with Image.open(glow_path) as image:
        if image.size != atlas_size:
            raise AssertionError(f"{label}: emissive eye texture has size {image.size}, expected {atlas_size}.")
    boxes, visible = validate_uv_bounds(target_model, atlas_size, label)
    return {
        "id": entry["id"],
        "model": entry["target_model"],
        "renderer": entry["target_renderer"],
        "layer_size": list(atlas_size),
        "boxes": boxes,
        "visible_faces": visible,
        "variants": checked_textures,
        "glow_texture": glow_path.relative_to(project_root).as_posix(),
        "historical_source": entry["historical_source"],
        "matches_historical_source_geometry": "source reviewed; model API adapted for Forge 1.20.1",
        "wires_yawn_and_defensive_bite": True,
    }



def verify(project_root: Path, donor_root: Path, independent_root: Path, manifest_path: Path, historical_root: Path | None = None) -> dict:
    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    if manifest.get("schema") != 1:
        raise AssertionError("Unsupported manifest schema.")
    entries = manifest.get("species", [])
    historical_entries = manifest.get("historical_models", [])
    multipart_entries = manifest.get("multipart_species", [])
    if not entries and not historical_entries and not multipart_entries:
        raise AssertionError("No transferred species are registered in model texture manifest.")

    found = discovered_models(project_root, manifest["tracked_model_categories"])
    declared = {entry["target_model"] for entry in entries}
    declared.update(entry["target_model"] for entry in historical_entries)
    for entry in entries:
        declared.update(model["target_model"] for model in entry.get("additional_models", []))
    for multipart in multipart_entries:
        declared.add(multipart["root_model"])
        declared.update(model["target_model"] for model in multipart["part_models"])
    if found != declared:
        raise AssertionError(
            "A tracked model is absent from or unregistered in the texture manifest. "
            f"Unregistered={sorted(found-declared)}; stale={sorted(declared-found)}."
        )

    target_layers = read_text(project_root / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2ModelLayers.java")
    target_events = read_text(project_root / "src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java")
    donor_layers = read_text(donor_root / "src/main/java/com/barl_inc/unusual_prehistory/registry/UP2ModelLayers.java")
    donor_events = read_text(donor_root / "src/main/java/com/barl_inc/unusual_prehistory/events/ClientModEvents.java")

    props = read_text(independent_root / "gradle.properties")
    if not re.search(r"(?m)^mod_version\s*=\s*2\.0\.0\s*$", props):
        raise AssertionError("Independent asset source is not UP2 2.0.0.")
    if not re.search(r"(?m)^minecraft_version\s*=\s*1\.21\.1\s*$", props):
        raise AssertionError("Independent asset source is not for Minecraft 1.21.1.")

    reports = []
    for entry in entries:
        label = f"{entry['id']}/{entry['class']}"
        target_model = read_text(project_root / entry["target_model"])
        target_renderer = read_text(project_root / entry["target_renderer"])
        relative_model = Path(entry["target_model"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
        relative_renderer = Path(entry["target_renderer"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
        source_kind = entry.get("source_kind", "pinned_donor")
        historical_checks = {}

        if source_kind == "historical":
            if historical_root is None:
                raise AssertionError(f"{label}: historical source requires --historical-root.")
            historical_prefix = historical_root / "src/main/java/com/barlinc/unusual_prehistory"
            donor_model = read_text(historical_prefix / relative_model)
            donor_renderer = read_text(historical_prefix / relative_renderer)
            donor_layers = read_text(historical_prefix / "registry/UP2ModelLayers.java")
            donor_events = read_text(historical_prefix / "events/ClientModEvents.java")

            for component, target_source, source_source in (
                ("model", target_model, donor_model),
                ("renderer", target_renderer, donor_renderer),
            ):
                normalized = target_source.replace(
                    "net.minecraftforge.api.distmarker.",
                    "net.neoforged.api.distmarker.",
                )
                if component == "model" and entry.get("historical_model_adapter") == "coelophysis_attack_state_hooks":
                    normalized = normalize_coelophysis_model_source(normalized)
                elif component == "model" and entry.get("historical_model_adapter") == "partial_tick_animation_helper":
                    normalized = normalize_partial_tick_animation_helper(
                        normalized, int(entry["partial_tick_animation_calls"]), label
                    )
                elif component == "model" and entry.get("historical_model_adapter") == "henodus_partial_tick_animation_helper":
                    normalized = normalize_henodus_partial_tick_animation_helper(normalized, label)
                if component == "renderer" and entry.get("historical_renderer_adapter") == "coelophysis_eepy":
                    normalized = normalize_coelophysis_renderer_source(normalized)
                if normalized != source_source:
                    raise AssertionError(f"{label}: target {component} differs from its pinned historical source.")
                historical_checks[component] = True

            if entry.get("source_entity"):
                target_entity = read_text(project_root / entry["source_entity"])
                relative_entity = Path(entry["source_entity"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
                source_entity = read_text(historical_prefix / relative_entity)
                adapter = entry.get("historical_entity_adapter")
                if adapter == "coelophysis":
                    normalized_entity = normalize_coelophysis_entity_source(target_entity)
                elif adapter == "bananogmius":
                    normalized_entity = normalize_bananogmius_entity_source(target_entity)
                else:
                    raise AssertionError(f"{label}: unknown historical entity adapter {adapter!r}.")
                if normalized_entity != source_entity:
                    raise AssertionError(f"{label}: target entity behavior differs from pinned historical source.")
                historical_checks["entity"] = True

            if entry.get("source_animations"):
                target_animations = read_text(project_root / entry["source_animations"])
                relative_animations = Path(entry["source_animations"]).relative_to("src/main/java/com/barlinc/unusual_prehistory")
                source_animations = read_text(historical_prefix / relative_animations)
                normalized = target_animations.replace(
                    "net.minecraftforge.api.distmarker.",
                    "net.neoforged.api.distmarker.",
                )
                if normalized != source_animations:
                    raise AssertionError(f"{label}: target animations differ from pinned historical source.")
                historical_checks["animations"] = True
        else:
            donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"
            donor_model = read_text(donor_prefix / relative_model)
            donor_renderer = read_text(donor_prefix / relative_renderer)

        target_builder = create_body_layer(target_model)
        if target_builder != create_body_layer(donor_model):
            source_label = "historical source" if source_kind == "historical" else "pinned UP2 donor"
            raise AssertionError(f"{label}: createBodyLayer() differs from {source_label}.")
        if entry.get("historical_model"):
            if historical_root is None:
                raise AssertionError(f"{label}: historical model atlas reference requires --historical-root.")
            historical_model_path = (
                historical_root
                / "src/main/java/com/barlinc/unusual_prehistory"
                / entry["historical_model"]
            )
            historical_model_source = read_text(historical_model_path)
            if target_builder != create_body_layer(historical_model_source):
                raise AssertionError(f"{label}: createBodyLayer() differs from the pinned historical Ichthyosaurus model.")
            historical_checks["historical_model_createBodyLayer"] = True
        independent_model_source = None
        if entry.get("independent_model"):
            independent_model_source = read_text(independent_root / entry["independent_model"])
            if target_builder != create_body_layer(independent_model_source):
                raise AssertionError(f"{label}: createBodyLayer() differs from independently pinned UP2 2.0.0 model.")

        atlas_size = verify_model_uvs.texture_size(target_model)
        if not atlas_size or verify_model_uvs.texture_size(donor_model) != atlas_size:
            raise AssertionError(f"{label}: target and declared source LayerDefinition dimensions differ.")
        if independent_model_source and verify_model_uvs.texture_size(independent_model_source) != atlas_size:
            raise AssertionError(f"{label}: independent reference LayerDefinition dimensions differ.")

        validate_layer(target_layers, target_events, entry, f"{label}/target")
        validate_layer(donor_layers, donor_events, entry, f"{label}/source")

        target_refs = validate_renderer(target_renderer, entry, f"{label}/target", "target_renderer_mode")
        donor_refs = validate_renderer(donor_renderer, entry, f"{label}/source", "donor_renderer_mode")

        if entry["target_renderer_mode"] in ("static", "sleep", "adult_baby"):
            if entry["target_renderer_mode"] == "static" and target_refs != [entry["target_resource"]]:
                raise AssertionError(f"{label}: target renderer/manifest ResourceLocation mismatch.")
            if entry["target_renderer_mode"] == "adult_baby" and target_refs != entry["target_resources"]:
                raise AssertionError(f"{label}: adult/baby renderer does not match its declared two textures.")
        else:
            if not entry.get("fallback"):
                raise AssertionError(f"{label}: variant renderer has no declared fallback texture.")
            validate_fallback(project_root, entry, label)

        source_asset_root = historical_root if source_kind == "historical" else donor_root
        if entry.get("renderer_path_override"):
            override = entry["renderer_path_override"]
            if not override.get("reason"):
                raise AssertionError(f"{label}: renderer path override has no reason.")
            orphan = source_asset_root / "src/main/resources/assets/unusual_prehistory" / override["donor_resource"]
            donor_resource_is_present = bool(override.get("allow_existing_donor_resource"))
            if orphan.exists() != donor_resource_is_present:
                raise AssertionError(f"{label}: donor path override presence does not match its explicit manifest declaration.")
        elif entry["donor_renderer_mode"] == "static" and entry["donor_renderer_resource"] != entry.get("target_resource"):
            raise AssertionError(f"{label}: source/target renderer paths differ without a documented override.")

        if entry.get("independent_renderer"):
            independent_renderer = read_text(independent_root / entry["independent_renderer"])
            validate_renderer(independent_renderer, entry, f"{label}/independent", "independent_renderer_mode")

        fallback = entry.get("fallback")
        if fallback and fallback.get("source_owner") and fallback.get("literal"):
            source_owner_root = historical_root if source_kind == "historical" else donor_root
            source_owner = read_text(source_owner_root / fallback["source_owner"])
            source_method = extract_method(source_owner, r"public\s+ResourceLocation\s+fallbackVariantTexture\s*\(\s*\)")
            if fallback["literal"] not in resource_refs(source_method):
                raise AssertionError(f"{label}: donor fallback texture path differs from the manifest.")

        boxes, visible = validate_uv_bounds(target_model, atlas_size, label)
        additional_model_reports = []
        for model in entry.get("additional_models", []):
            if source_kind != "historical" or historical_root is None:
                raise AssertionError(f"{label}: additional historical models require a pinned historical source.")
            additional_model_reports.append(validate_additional_historical_model(
                project_root, historical_root, target_layers, target_events,
                donor_layers, donor_events, model, entry["id"]
            ))

        assets = []
        for asset in entry["assets"]:
            asset_label = f"{label}/{asset.get('role', 'body')}"
            if asset.get("renderer_layer_class"):
                if not asset.get("resource_owner"):
                    raise AssertionError(f"{asset_label}: renderer layer has no resource_owner.")
                layer_source = read_text(project_root / asset["resource_owner"])
                validate_renderer_layer(target_renderer, layer_source, entry, asset, asset_label)
            assets.append(
                validate_asset(project_root, donor_root, independent_root, asset, atlas_size, asset_label, historical_root=historical_root)
            )
        if not assets:
            raise AssertionError(f"{label}: no texture assets registered.")
        if entry["target_renderer_mode"] in ("static", "sleep"):
            resource_asset = next((a for a in assets if a["target_path"] == entry["target_resource"]), None)
            if not resource_asset:
                raise AssertionError(f"{label}: renderer body resource has no matching texture asset.")
            if entry["target_renderer_mode"] == "sleep":
                sleep_asset = next((a for a in assets if a["target_path"] == entry["sleep_resource"]), None)
                if not sleep_asset:
                    raise AssertionError(f"{label}: sleep renderer resource has no matching texture asset.")
        if entry["target_renderer_mode"] == "adult_baby":
            for required_path in entry["target_resources"]:
                if not any(asset["target_path"] == required_path for asset in assets):
                    raise AssertionError(f"{label}: adult/baby renderer texture has no matching pinned PNG: {required_path}.")
        if entry["target_renderer_mode"] == "variant":
            fallback = entry["fallback"]
            fallback_path = fallback.get("literal") or fallback.get("resolved")
            if not fallback_path or not any(asset["target_path"] == fallback_path for asset in assets):
                raise AssertionError(f"{label}: computed fallback texture has no matching pinned PNG.")
        reports.append({
            "id": entry["id"],
            "model": entry["target_model"],
            "renderer": entry["target_renderer"],
            "layer_size": list(atlas_size),
            "boxes": boxes,
            "visible_faces": visible,
            "target_renderer_refs": target_refs,
            "donor_renderer_refs": donor_refs,
            "assets": assets,
            "renderer_path_override": entry.get("renderer_path_override"),
            "source_kind": source_kind,
            "historical_source": entry.get("historical_source"),
            "historical_checks": historical_checks,
            "additional_models": additional_model_reports,
            "matches_pinned_donor_createBodyLayer": source_kind != "historical",
            "matches_declared_source_createBodyLayer": True,
            "matches_independent_createBodyLayer": bool(independent_model_source),
        })

    reports.extend(validate_historical_model(project_root, target_layers, target_events, entry) for entry in historical_entries)
    reports.extend(validate_multipart_species(project_root, donor_root, entry) for entry in multipart_entries)

    return {
        "schema": 1,
        "acceptance": "PASS",
        "tracked_model_count": len(found),
        "verified_pair_count": len(reports),
        "species": reports,
    }


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--project-root", type=Path, default=Path("."))
    parser.add_argument("--donor-root", type=Path, required=True)
    parser.add_argument("--independent-root", type=Path, required=True)
    parser.add_argument("--manifest", type=Path, default=Path("tools/model_texture_pair_manifest.json"))
    parser.add_argument("--report", type=Path)
    parser.add_argument("--historical-root", type=Path)
    args = parser.parse_args()

    root = args.project_root.resolve()
    historical_root = args.historical_root.resolve() if args.historical_root else None
    report = verify(root, args.donor_root.resolve(), args.independent_root.resolve(), (root / args.manifest).resolve(), historical_root)
    rendered = json.dumps(report, indent=2)
    if args.report:
        output = (root / args.report).resolve()
        output.parent.mkdir(parents=True, exist_ok=True)
        output.write_text(rendered, encoding="utf-8")
    print(rendered)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
