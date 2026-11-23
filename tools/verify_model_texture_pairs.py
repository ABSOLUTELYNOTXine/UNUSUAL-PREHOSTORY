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
    if not re.search(rf"\bMobRenderer\s*<\s*{cls}\s*,\s*{cls}Model\s*>", source):
        raise AssertionError(f"{label}: MobRenderer model type does not match {entry['class']}Model.")
    constant = re.escape(entry["layer_constant"])
    if not re.search(rf"context\.bakeLayer\s*\(\s*UP2ModelLayers\.{constant}\s*\)", source):
        raise AssertionError(f"{label}: renderer does not bake UP2ModelLayers.{entry['layer_constant']}.")

    refs = resource_refs(source)
    mode = entry[mode_key]
    if mode == "static":
        expected = entry["target_resource"] if mode_key != "donor_renderer_mode" else entry["donor_renderer_resource"]
        if refs != [expected]:
            raise AssertionError(f"{label}: expected renderer path [{expected}], found {refs}.")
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


def validate_asset(project_root: Path, donor_root: Path, independent_root: Path, asset: dict, atlas_size: tuple[int, int], label: str) -> dict:
    target_rel, source_rel = Path(asset["target_path"]), Path(asset["source_path"])
    for rel in (target_rel, source_rel):
        if not safe_texture_path(rel):
            raise AssertionError(f"{label}: invalid asset path {rel}.")

    target = project_root / "src/main/resources/assets/unusual_prehistory" / target_rel
    if asset["source"] == "donor":
        source_root = donor_root / "src/main/resources/assets/unusual_prehistory"
    elif asset["source"] == "independent":
        source_root = independent_root / "src/main/resources/assets/unusual_prehistory"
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
    if dimensions != atlas_size:
        raise AssertionError(f"{label}: atlas dimensions {dimensions} do not match model {atlas_size}.")

    owner = asset.get("resource_owner")
    if owner:
        owner_refs = resource_refs(read_text(project_root / owner))
        if asset["target_path"] not in owner_refs:
            raise AssertionError(f"{label}: resource owner {owner} does not reference {asset['target_path']}; found {owner_refs}.")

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
        if source.count(target_position_method) == 1:
            source = source.replace(target_position_method, donor_position_method, 1)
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
        raise AssertionError("ArthropleuraPart movement must preserve the donor's smoothed-speed, index-based offset and deceleration response.")
    if part_source.count(expected_spawn_spacing) != 1:
        raise AssertionError("ArthropleuraPart must create each segment at the donor's 0.9x-scaled initial offset.")
    if "private double prevHeadSpeed;" not in part_source:
        raise AssertionError("ArthropleuraPart is missing the donor's per-segment speed history.")
    tick_method = extract_braced_declaration(part_source, "public void tick()")
    client_tick = tick_method.split("if (this.level().isClientSide) {", 1)[1].split("\n        }\n        else", 1)[0]
    if "this.reapplyPosition();" not in client_tick or "tickPartPosition" in client_tick:
        raise AssertionError("Arthropleura client segments must use normal per-entity interpolation, without local follower re-anchoring.")
    if part_source.count("this.move(MoverType.SELF, this.getDeltaMovement());") != 1:
        raise AssertionError("Arthropleura server follower must apply the donor movement call exactly once.")
    for token in ("Mth.lerp(0.5D, prevHeadSpeed, headSpeed)", "speedDelta * 6.0D", "Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)", "1.0F + (this.getIndex() * 0.08F)", "offset -= speedScale * 0.25F * scale * indexScale"):
        if token not in part_source:
            raise AssertionError(f"ArthropleuraPart donor spacing term is missing: {token}")
    if "localOffset.normalize()" in part_source:
        raise AssertionError("ArthropleuraPart contains the removed fixed-spacing correction.")


def validate_austroraptor_wander(project_root: Path) -> dict:
    source = read_text(project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java")
    goals = extract_braced_declaration(source, "protected void registerGoals()")
    expected_goal = "new PrehistoricWanderGoal(this, 1.0D, 18, 7, 120, false)"
    if expected_goal not in goals:
        raise AssertionError("Austroraptor wander must use the pinned donor's 18-block radius, 7-block height and 120-tick interval.")
    forbidden_lock_tokens = ("WANDER_DIRECTION_LOCKED", "AustroraptorWanderGoal", "isWanderingDirectionLocked", "setWanderingDirectionLocked")
    if any(token in source for token in forbidden_lock_tokens):
        raise AssertionError("Austroraptor must not hold a wander-only heading lock that blocks navigation path turns.")
    move_control = extract_braced_declaration(source, "private static class AustroraptorMoveControl extends PrehistoricMoveControl")
    if "LivingEntity target = this.austroraptor.getTarget();" not in move_control or "Mth.atan2(z, x)" not in move_control:
        raise AssertionError("Austroraptor's target-facing movement correction is missing.")
    if move_control.count("super.rotateBody();") != 1:
        raise AssertionError("Austroraptor must delegate non-combat movement rotation to the active navigation path node.")
    return {
        "wander_search_radius_blocks": 18,
        "wander_vertical_range_blocks": 7,
        "wander_interval_ticks": 120,
        "wander_heading_lock": False,
        "navigation_path_turning": True,
    }


def validate_austroraptor_attack_goal(project_root: Path, donor_root: Path) -> dict:
    relative = Path("entity/mob/mesozoic/Austroraptor.java")
    target_prefix = project_root / "src/main/java/com/barlinc/unusual_prehistory"
    donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"
    target_source = read_text(target_prefix / relative)
    donor_source = read_text(donor_prefix / relative)
    marker = "private static class AustroraptorAttackGoal extends AttackGoal"
    target_goal = extract_braced_declaration(target_source, marker)
    donor_goal = extract_braced_declaration(donor_source, marker)
    if target_goal != donor_goal:
        raise AssertionError("Austroraptor attack/chase goal differs from the pinned donor; path requests must occur every AI tick.")
    if "ticksUntilNextPathRecalculation" in target_goal or "lastPathTargetPosition" in target_goal:
        raise AssertionError("Austroraptor contains the removed target-only path-throttling behavior.")
    if "this.austroraptor.getNavigation().moveTo(target, 1.8D);" not in target_goal:
        raise AssertionError("Austroraptor donor chase-speed/path request is missing.")
    return {
        "matches_pinned_donor_attack_goal": True,
        "chase_path_request": "every AI tick",
    }


def verify(project_root: Path, donor_root: Path, independent_root: Path, manifest_path: Path) -> dict:
    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    if manifest.get("schema") != 1:
        raise AssertionError("Unsupported manifest schema.")
    entries = manifest.get("species", [])
    multipart_entries = manifest.get("multipart_species", [])
    if not entries and not multipart_entries:
        raise AssertionError("No transferred species are registered in model texture manifest.")
    austroraptor_attack_report = validate_austroraptor_attack_goal(project_root, donor_root)
    austroraptor_wander_report = validate_austroraptor_wander(project_root)

    found = discovered_models(project_root, manifest["tracked_model_categories"])
    declared = {entry["target_model"] for entry in entries}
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
        donor_prefix = donor_root / "src/main/java/com/barl_inc/unusual_prehistory"
        donor_model = read_text(donor_prefix / relative_model)
        donor_renderer = read_text(donor_prefix / relative_renderer)

        target_builder = create_body_layer(target_model)
        if target_builder != create_body_layer(donor_model):
            raise AssertionError(f"{label}: createBodyLayer() differs from pinned UP2 donor.")
        independent_model_source = None
        if entry.get("independent_model"):
            independent_model_source = read_text(independent_root / entry["independent_model"])
            if target_builder != create_body_layer(independent_model_source):
                raise AssertionError(f"{label}: createBodyLayer() differs from independently pinned UP2 2.0.0 model.")

        atlas_size = verify_model_uvs.texture_size(target_model)
        if not atlas_size or verify_model_uvs.texture_size(donor_model) != atlas_size:
            raise AssertionError(f"{label}: target and pinned donor LayerDefinition dimensions differ.")
        if independent_model_source and verify_model_uvs.texture_size(independent_model_source) != atlas_size:
            raise AssertionError(f"{label}: independent reference LayerDefinition dimensions differ.")

        validate_layer(target_layers, target_events, entry, f"{label}/target")
        validate_layer(donor_layers, donor_events, entry, f"{label}/donor")

        target_refs = validate_renderer(target_renderer, entry, f"{label}/target", "target_renderer_mode")
        donor_refs = validate_renderer(donor_renderer, entry, f"{label}/donor", "donor_renderer_mode")

        if entry["target_renderer_mode"] == "static":
            if target_refs != [entry["target_resource"]]:
                raise AssertionError(f"{label}: target renderer/manifest ResourceLocation mismatch.")
        else:
            if not entry.get("fallback"):
                raise AssertionError(f"{label}: variant renderer has no declared fallback texture.")
            validate_fallback(project_root, entry, label)

        if entry.get("renderer_path_override"):
            override = entry["renderer_path_override"]
            if not override.get("reason"):
                raise AssertionError(f"{label}: renderer path override has no reason.")
            orphan = donor_root / "src/main/resources/assets/unusual_prehistory" / override["donor_resource"]
            if orphan.exists():
                raise AssertionError(f"{label}: donor path override is no longer justified; source path now exists.")
        elif entry["donor_renderer_mode"] == "static" and entry["donor_renderer_resource"] != entry.get("target_resource"):
            raise AssertionError(f"{label}: donor/target renderer paths differ without a documented override.")

        if entry.get("independent_renderer"):
            independent_renderer = read_text(independent_root / entry["independent_renderer"])
            validate_renderer(independent_renderer, entry, f"{label}/independent", "independent_renderer_mode")

        fallback = entry.get("fallback")
        if fallback and fallback.get("source_owner") and fallback.get("literal"):
            source_owner = read_text(donor_root / fallback["source_owner"])
            source_method = extract_method(source_owner, r"public\s+ResourceLocation\s+fallbackVariantTexture\s*\(\s*\)")
            if fallback["literal"] not in resource_refs(source_method):
                raise AssertionError(f"{label}: donor fallback texture path differs from the manifest.")

        boxes, visible = validate_uv_bounds(target_model, atlas_size, label)
        assets = []
        for asset in entry["assets"]:
            asset_label = f"{label}/{asset.get('role', 'body')}"
            if asset.get("renderer_layer_class"):
                if not asset.get("resource_owner"):
                    raise AssertionError(f"{asset_label}: renderer layer has no resource_owner.")
                layer_source = read_text(project_root / asset["resource_owner"])
                validate_renderer_layer(target_renderer, layer_source, entry, asset, asset_label)
            assets.append(
                validate_asset(project_root, donor_root, independent_root, asset, atlas_size, asset_label)
            )
        if not assets:
            raise AssertionError(f"{label}: no texture assets registered.")
        if entry["target_renderer_mode"] == "static":
            resource_asset = next((a for a in assets if a["target_path"] == entry["target_resource"]), None)
            if not resource_asset:
                raise AssertionError(f"{label}: static renderer resource has no matching texture asset.")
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
            "matches_pinned_donor_createBodyLayer": True,
            "matches_independent_createBodyLayer": bool(independent_model_source),
        })

    reports.extend(validate_multipart_species(project_root, donor_root, entry) for entry in multipart_entries)

    return {
        "schema": 1,
        "acceptance": "PASS",
        "tracked_model_count": len(found),
        "verified_pair_count": len(reports),
        "austroraptor_attack_goal": austroraptor_attack_report,
        "austroraptor_wander": austroraptor_wander_report,
        "species": reports,
    }


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--project-root", type=Path, default=Path("."))
    parser.add_argument("--donor-root", type=Path, required=True)
    parser.add_argument("--independent-root", type=Path, required=True)
    parser.add_argument("--manifest", type=Path, default=Path("tools/model_texture_pair_manifest.json"))
    parser.add_argument("--report", type=Path)
    args = parser.parse_args()

    root = args.project_root.resolve()
    report = verify(root, args.donor_root.resolve(), args.independent_root.resolve(), (root / args.manifest).resolve())
    rendered = json.dumps(report, indent=2)
    if args.report:
        output = (root / args.report).resolve()
        output.parent.mkdir(parents=True, exist_ok=True)
        output.write_text(rendered, encoding="utf-8")
    print(rendered)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
