package net.potionstudios.biomeswevegone.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.Level;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.level.block.entities.FrostedAmberBlockEntity;
import org.jetbrains.annotations.NotNull;

public class FrostedAmberBlockEntityRenderer implements BlockEntityRenderer<FrostedAmberBlockEntity> {
    private static final float BOTTLE_SCALE = 0.3F;
    private static final long POSITION_SEED_MULTIPLIER = 0x9E3779B97F4A7C15L;
    private final ItemRenderer itemRenderer;

    public FrostedAmberBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(@NotNull FrostedAmberBlockEntity blockEntity, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Level level = blockEntity.getLevel();
        if (level == null)
            return;

        int fullBottles = blockEntity.getFullBottles();
        int totalBottles = fullBottles + blockEntity.getEmptyBottles();
        int brightestLight = getBrightestNeighborLight(level, blockEntity.getBlockPos());

        for (int index = 0; index < totalBottles; index++) {
            ItemStack bottle = index < fullBottles ? new ItemStack(BWGItems.FROST_AMBER_BOTTLE.get()) : new ItemStack(Items.GLASS_BOTTLE);
            renderBottle(blockEntity.getBlockPos(), index, bottle, level, brightestLight, poseStack, bufferSource);
        }
    }

    private void renderBottle(BlockPos pos, int index, ItemStack bottle, Level level, int packedLight, PoseStack poseStack, MultiBufferSource bufferSource) {
        RandomSource random = RandomSource.create(pos.asLong() ^ (long) index * POSITION_SEED_MULTIPLIER);
        poseStack.pushPose();
        poseStack.translate(0.2F + random.nextFloat() * 0.6F, 0.2F + random.nextFloat() * 0.6F, 0.2F + random.nextFloat() * 0.6F);
        poseStack.mulPose(Axis.XP.rotationDegrees(random.nextFloat() * 360.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(random.nextFloat() * 360.0F));
        poseStack.scale(BOTTLE_SCALE, BOTTLE_SCALE, BOTTLE_SCALE);
        itemRenderer.renderStatic(bottle, ItemDisplayContext.FIXED, packedLight, OverlayTexture.NO_OVERLAY, poseStack, bufferSource, level, index);
        poseStack.popPose();
    }

    private int getBrightestNeighborLight(Level level, BlockPos pos) {
        int blockLight = 0;
        int skyLight = 0;
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.relative(direction);
            blockLight = Math.max(blockLight, level.getBrightness(LightLayer.BLOCK, neighborPos));
            skyLight = Math.max(skyLight, level.getBrightness(LightLayer.SKY, neighborPos));
        }
        return LightTexture.pack(blockLight, skyLight);
    }
}