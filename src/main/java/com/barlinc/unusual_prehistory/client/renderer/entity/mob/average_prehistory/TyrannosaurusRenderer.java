package com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory;

import com.barlinc.unusual_prehistory.registry.AP2Resources;

import com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory.TyrannosaurusModel;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.layers.TyrannosaurusEyesLayer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.layers.TyrannosaurusHeldMobLayer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.layers.TyrannosaurusRiderLayer;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import com.barlinc.unusual_prehistory.registry.AP2ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class TyrannosaurusRenderer extends MobRenderer<Tyrannosaurus, TyrannosaurusModel> {

    private static final ResourceLocation TEXTURE = AP2Resources.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus.png");
    private static final ResourceLocation EEPY_TEXTURE = AP2Resources.modPrefix("textures/entity/tyrannosaurus/eepy_tyrannosaurus.png");
    private static final ResourceLocation ANGRY_TEXTURE = AP2Resources.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus_enraged.png");

    public TyrannosaurusRenderer(EntityRendererProvider.Context context) {
        super(context, new TyrannosaurusModel(context.bakeLayer(AP2ModelLayers.TYRANNOSAURUS)), 1.0F);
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
        return entity.isKnockedOut() || entity.getPose() == UP3Poses.KNOCKOUT.get() || entity.getPose() == UP3Poses.REVIVE.get();
    }
}
