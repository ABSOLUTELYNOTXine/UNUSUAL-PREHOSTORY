package com.barlinc.unusual_prehistory.client.models.entity.bedrock;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.client.animation.bedrock.BedrockAnimationLibrary;
import com.barlinc.unusual_prehistory.client.animation.bedrock.BedrockGeoLoader;
import com.barlinc.unusual_prehistory.client.models.entity.UP2Model;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

public class VelociraptorModel extends UP2Model<Velociraptor> {
    private static final ResourceLocation GEOMETRY = UnusualPrehistory2.modPrefix("geo/velociraptor.geo.json");
    private static final ResourceLocation ANIMATIONS = UnusualPrehistory2.modPrefix("animations/velociraptor.animation.json");

    private final ModelPart root;
    private final ModelPart head;
    private final Map<String, ModelPart> bones = new HashMap<>();
    private final BedrockAnimationLibrary animationLibrary;

    public VelociraptorModel(ModelPart bakedRoot) {
        super(1.0F, 0.0F);
        this.root = bakedRoot.getChild("root");
        this.head = this.root.getChild("body_main").getChild("body_overlay").getChild("body")
                .getChild("neck1_overlay").getChild("neck1")
                .getChild("neck2_overlay").getChild("neck2")
                .getChild("head_overlay").getChild("head");
        collectBones("root", this.root);
        this.animationLibrary = BedrockAnimationLibrary.load(ANIMATIONS);
        if (!this.animationLibrary.contains("animation.velociraptor.walk")
                || this.animationLibrary.size() != 21) {
            throw new IllegalStateException("The pinned Velociraptor animation set is incomplete");
        }
    }

    public static LayerDefinition createBodyLayer() {
        return BedrockGeoLoader.createLayer(GEOMETRY);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(Velociraptor entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);

        if (entity.isBaby()) {
            this.head.xScale = 1.75F;
            this.head.yScale = 1.75F;
            this.head.zScale = 1.75F;
        }

        float partialTicks = ageInTicks - entity.tickCount;
        this.apply(entity.idleAnimationState, "animation.velociraptor.idle", ageInTicks, partialTicks);
        this.apply(entity.walkAnimationState, "animation.velociraptor.walk", ageInTicks, partialTicks);
        this.apply(entity.runAnimationState, "animation.velociraptor.run", ageInTicks, partialTicks);
        this.apply(entity.swimAnimationState, "animation.velociraptor.swim", ageInTicks, partialTicks);
        this.apply(entity.jumpAnimationState, "animation.velociraptor.jump", ageInTicks, partialTicks);
        this.apply(entity.eepyAnimationState, "animation.velociraptor.sleep", ageInTicks, partialTicks);
        this.apply(entity.sitAnimationState, "animation.velociraptor.sit", ageInTicks, partialTicks);

        this.apply(entity.lookout1AnimationState, "animation.velociraptor.lookout_blend1", ageInTicks, partialTicks);
        this.apply(entity.lookout2AnimationState, "animation.velociraptor.lookout_blend2", ageInTicks, partialTicks);
        this.apply(entity.chatterAnimationState, "animation.velociraptor.chatter_blend", ageInTicks, partialTicks);
        this.apply(entity.scratch1AnimationState, "animation.velociraptor.scratch_blend1", ageInTicks, partialTicks);
        this.apply(entity.scratch2AnimationState, "animation.velociraptor.scratch_blend2", ageInTicks, partialTicks);
        this.apply(entity.preen1AnimationState, "animation.velociraptor.preen1", ageInTicks, partialTicks);
        this.apply(entity.preen2AnimationState, "animation.velociraptor.preen2", ageInTicks, partialTicks);

        this.apply(entity.sitStartAnimationState, "animation.velociraptor.sit_start", ageInTicks, partialTicks);
        this.apply(entity.sitEndAnimationState, "animation.velociraptor.sit_end", ageInTicks, partialTicks);

        switch (entity.getPokeVariant()) {
            case 2 -> this.apply(entity.pokeAnimationState, "animation.velociraptor.poke_blend2", ageInTicks, partialTicks);
            case 3 -> this.apply(entity.pokeAnimationState, "animation.velociraptor.poke_blend3", ageInTicks, partialTicks);
            default -> this.apply(entity.pokeAnimationState, "animation.velociraptor.poke_blend1", ageInTicks, partialTicks);
        }

        this.apply(entity.biteAnimationState, "animation.velociraptor.bite_blend", ageInTicks, partialTicks);
        this.apply(entity.kickAnimationState, "animation.velociraptor.kick", ageInTicks, partialTicks);

        if (!entity.isRunning() && !entity.isEepy() && !entity.isSitting()) {
            this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        }
    }

    private void apply(SmoothAnimationState state, String animation, float ageInTicks, float partialTicks) {
        if (!state.isActive(partialTicks)) {
            return;
        }
        state.updateTime(ageInTicks, 1.0F);
        this.animationLibrary.apply(this.bones, animation, state.getAccumulatedTime() / 1000.0F, state.factor(partialTicks));
    }

    private void collectBones(String name, ModelPart part) {
        this.bones.put(name, part);
        for (Map.Entry<String, ModelPart> child : part.children.entrySet()) {
            this.collectBones(child.getKey(), child.getValue());
        }
    }
}
