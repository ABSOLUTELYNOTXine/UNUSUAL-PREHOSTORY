package com.barlinc.unusual_prehistory.client.renderer.block;

import com.barlinc.unusual_prehistory.blocks.PlushieBlock;
import com.barlinc.unusual_prehistory.blocks.entity.PlushieBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;

public class PlushieBlockRenderer implements BlockEntityRenderer<PlushieBlockEntity> {

    private final BlockRenderDispatcher blockRenderer;

    public PlushieBlockRenderer(BlockEntityRendererProvider.Context context) {
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(@NotNull PlushieBlockEntity blockEntity, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Level level = blockEntity.getLevel();
        if (level == null) {
            return;
        }

        BlockState state = blockEntity.getBlockState();
        BlockPos pos = blockEntity.getBlockPos();
        float rotation = state.getValue(PlushieBlock.ROTATION) * 22.5F;

        ModelBlockRenderer.enableCaching();
        poseStack.pushPose();
        poseStack.translate(0.5D, 0.0D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-rotation));

        float squish = blockEntity.getSquishAmount(partialTicks);
        float scale = (float) Math.sin(squish * Math.PI) * 0.125F;
        poseStack.scale(1.0F + scale, 1.0F - scale, 1.0F + scale);
        poseStack.translate(-0.5D, 0.0D, -0.5D);

        RandomSource random = RandomSource.create(state.getSeed(pos));
        var model = blockRenderer.getBlockModel(state);
        for (var renderType : model.getRenderTypes(state, random, ModelData.EMPTY)) {
            VertexConsumer consumer = bufferSource.getBuffer(renderType);
            blockRenderer.getModelRenderer().tesselateBlock(
                    level,
                    model,
                    state,
                    pos,
                    poseStack,
                    consumer,
                    false,
                    RandomSource.create(state.getSeed(pos)),
                    state.getSeed(pos),
                    packedOverlay,
                    ModelData.EMPTY,
                    renderType
            );
        }

        poseStack.popPose();
        ModelBlockRenderer.clearCache();
    }
}
