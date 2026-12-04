package com.barlinc.unusual_prehistory.client.models.entity.geckolib;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Archelon;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class ArchelonGeoModel extends GeoModel<Archelon> {
    private static final ResourceLocation MODEL = UnusualPrehistory2.modPrefix("geo/archelon.geo.json");
    private static final ResourceLocation TEXTURE = UnusualPrehistory2.modPrefix("textures/entity/archelon.png");
    private static final ResourceLocation ANIMATIONS = UnusualPrehistory2.modPrefix("animations/archelon.animation.json");

    @Override
    public ResourceLocation getModelResource(Archelon animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(Archelon animatable) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(Archelon animatable) {
        return ANIMATIONS;
    }

    @Override
    public void setCustomAnimations(Archelon animatable, long instanceId, AnimationState<Archelon> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);
        if (animationState == null || !animatable.isInWater()) {
            return;
        }

        CoreGeoBone body = this.getAnimationProcessor().getBone("Body");
        CoreGeoBone tail = this.getAnimationProcessor().getBone("Tail");
        EntityModelData modelData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
        if (body == null || tail == null || modelData == null) {
            return;
        }

        body.setRotX(modelData.headPitch() * (Mth.DEG_TO_RAD / 7.0F));
        body.setRotZ(Mth.clamp(
                Mth.lerp(0.1F, Mth.cos(animatable.yBodyRot * 0.1F) * 0.1F, 1.0F),
                -15.0F, 15.0F
        ));
        tail.setRotZ(tail.getRotY() + modelData.netHeadYaw() * (Mth.DEG_TO_RAD / 1.5F));
    }
}
