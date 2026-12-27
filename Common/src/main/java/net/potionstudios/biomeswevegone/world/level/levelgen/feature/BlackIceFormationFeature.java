
package net.potionstudios.biomeswevegone.world.level.levelgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;

import java.util.ArrayList;
import java.util.List;


public class BlackIceFormationFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_HEIGHT = 12;
    private static final int MAX_HEIGHT = 55;

    private static final int MIN_PEAK_RADIUS = 4;
    private static final int MAX_PEAK_RADIUS = 8;

    private static final int MIN_PEAKS = 3;
    private static final int MAX_PEAKS = 7;

    private static final int EMBED_DEPTH = 4;

    public BlackIceFormationFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    private record Peak(int x, int z, int radius, int height) {}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {

        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        int peakCount = random.nextIntBetweenInclusive(MIN_PEAKS, MAX_PEAKS);

        List<Peak> peaks = new ArrayList<>();

        for (int i = 0; i < peakCount; i++) {

            int offsetX = random.nextIntBetweenInclusive(-5, 5);
            int offsetZ = random.nextIntBetweenInclusive(-5, 5);

            int radius = random.nextIntBetweenInclusive(
                    MIN_PEAK_RADIUS,
                    MAX_PEAK_RADIUS
            );

            int height = random.nextIntBetweenInclusive(
                    MIN_HEIGHT,
                    MAX_HEIGHT
            );

            peaks.add(new Peak(offsetX, offsetZ, radius, height));
        }

        int maxRadius = 0;

        for (Peak peak : peaks) {
            maxRadius = Math.max(
                    maxRadius,
                    Math.max(Math.abs(peak.x), Math.abs(peak.z)) + peak.radius
            );
        }

        boolean placedAny = false;

        for (int dx = -maxRadius; dx <= maxRadius; dx++) {
            for (int dz = -maxRadius; dz <= maxRadius; dz++) {

                int worldX = origin.getX() + dx;
                int worldZ = origin.getZ() + dz;

                int surfaceY = level.getHeight(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        worldX,
                        worldZ
                );

                double columnHeight = 0;

                for (Peak peak : peaks) {

                    double distance = Math.sqrt(
                            Math.pow(dx - peak.x, 2) +
                                    Math.pow(dz - peak.z, 2)
                    );

                    if (distance > peak.radius) {
                        continue;
                    }

                    double falloff = 1.0 - (distance / peak.radius);

                    double contribution = peak.height *
                            falloff * falloff * (3.0 - 2.0 * falloff);

                    columnHeight = Math.max(columnHeight, contribution);
                }

                if (columnHeight < 1) {
                    continue;
                }

                int topY = surfaceY + (int) Math.round(columnHeight);
                int bottomY = surfaceY - EMBED_DEPTH;

                for (int y = bottomY; y <= topY; y++) {

                    if (y < level.getMinBuildHeight() ||
                            y >= level.getMaxBuildHeight()) {
                        continue;
                    }

                    BlockPos pos = new BlockPos(worldX, y, worldZ);

                    BlockState existing = level.getBlockState(pos);

                    if (!isReplaceableTerrain(existing)) {
                        continue;
                    }

                    BlockState iceState = random.nextInt(4) == 0
                            ? BWGBlocks.BLACK_ICE.get().defaultBlockState()
                            : BWGBlocks.PACKED_BLACK_ICE.get().defaultBlockState();

                    level.setBlock(pos, iceState, 2);

                    placedAny = true;
                }
            }
        }

        return placedAny;
    }

    private static boolean isReplaceableTerrain(BlockState state) {

        return state.isAir()
                || state.canBeReplaced()
                || state.is(BlockTags.DIRT)
                || state.is(BlockTags.BASE_STONE_OVERWORLD)
                || state.is(Blocks.SNOW_BLOCK)
                || state.is(Blocks.PACKED_ICE);
    }
}
