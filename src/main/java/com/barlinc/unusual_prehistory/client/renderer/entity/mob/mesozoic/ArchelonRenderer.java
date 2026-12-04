package com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.client.models.entity.geckolib.ArchelonGeoModel;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Archelon;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class ArchelonRenderer extends GeoEntityRenderer<Archelon> {
    public ArchelonRenderer(EntityRendererProvider.Context context) {
        super(context, new ArchelonGeoModel());
        this.shadowRadius = 0.9F;
    }

    @Override
    public float getMotionAnimThreshold(Archelon animatable) {
        return 0.008F;
    }
}
