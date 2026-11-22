package com.platypushasnohat.average_prehistory.client.renderer;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.client.models.entity.TyrannosaurusModel;
import com.platypushasnohat.average_prehistory.client.renderer.layer.TyrannosaurusEyesLayer;
import com.platypushasnohat.average_prehistory.client.renderer.layer.TyrannosaurusHeldMobLayer;
import com.platypushasnohat.average_prehistory.client.renderer.layer.TyrannosaurusRiderLayer;
import com.platypushasnohat.average_prehistory.entity.Tyrannosaurus;
import com.platypushasnohat.average_prehistory.entity.utils.APPoses;
import com.platypushasnohat.average_prehistory.registry.APModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class TyrannosaurusRenderer extends MobRenderer<Tyrannosaurus, TyrannosaurusModel> {

    private static final ResourceLocation TEXTURE = AveragePrehistory.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus.png");
    private static final ResourceLocation EEPY_TEXTURE = AveragePrehistory.modPrefix("textures/entity/tyrannosaurus/eepy_tyrannosaurus.png");
    private static final ResourceLocation ANGRY_TEXTURE = AveragePrehistory.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus_enraged.png");

    public TyrannosaurusRenderer(EntityRendererProvider.Context context) {
        super(context, new TyrannosaurusModel(context.bakeLayer(APModelLayers.TYRANNOSAURUS)), 1.0F);
        this.addLayer(new TyrannosaurusRiderLayer(this));
        this.addLayer(new TyrannosaurusHeldMobLayer(this));
        this.addLayer(new TyrannosaurusEyesLayer(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Tyrannosaurus entity) {
        if (entity.isAngry()) return ANGRY_TEXTURE;
        else if (entity.isKnockedOut()) return EEPY_TEXTURE;
        else return TEXTURE;
    }

    @Override
    protected float getFlipDegrees(@NotNull Tyrannosaurus entity) {
        return this.isKnockedOut(entity) ? 0.0F : super.getFlipDegrees(entity);
    }

    private boolean isKnockedOut(Tyrannosaurus entity) {
        return entity.isKnockedOut() || entity.getPose() == APPoses.KNOCKOUT.get() || entity.getPose() == APPoses.REVIVE.get();
    }
}
