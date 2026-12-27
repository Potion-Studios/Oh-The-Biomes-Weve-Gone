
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

public class BorealisFormationFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_HEIGHT = 20;
    private static final int MAX_HEIGHT = 50;

    private static final int MIN_PEAK_WIDTH = 6;
    private static final int MAX_PEAK_WIDTH = 11;

    private static final int MIN_PEAK_DEPTH = 2;
    private static final int MAX_PEAK_DEPTH = 4;

    private static final int MIN_PEAKS = 3;
    private static final int MAX_PEAKS = 7;

    private static final int EMBED_DEPTH = 12;

    private static final double PEAK_FLATNESS = 0.25D;
    private static final double SHAPE_POWER = 1.5D;

    public BorealisFormationFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    private record Peak(
            int x,
            int z,
            int width,
            int depth,
            int height
    ) {}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {

        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        int peakCount = random.nextIntBetweenInclusive(
                MIN_PEAKS,
                MAX_PEAKS
        );

        List<Peak> peaks = new ArrayList<>();

        for (int i = 0; i < peakCount; i++) {

            int offsetX = random.nextIntBetweenInclusive(-5, 5);
            int offsetZ = random.nextIntBetweenInclusive(-5, 5);

            int width = random.nextIntBetweenInclusive(
                    MIN_PEAK_WIDTH,
                    MAX_PEAK_WIDTH
            );

            int depth = random.nextIntBetweenInclusive(
                    MIN_PEAK_DEPTH,
                    MAX_PEAK_DEPTH
            );

            int height = random.nextIntBetweenInclusive(
                    MIN_HEIGHT,
                    MAX_HEIGHT
            );

            peaks.add(new Peak(
                    offsetX,
                    offsetZ,
                    width,
                    depth,
                    height
            ));
        }

        int maxRadiusX = 0;
        int maxRadiusZ = 0;

        for (Peak peak : peaks) {

            maxRadiusX = Math.max(
                    maxRadiusX,
                    Math.abs(peak.x) + peak.width
            );

            maxRadiusZ = Math.max(
                    maxRadiusZ,
                    Math.abs(peak.z) + peak.depth
            );
        }

        boolean placedAny = false;

        BlockState borealisIce =
                BWGBlocks.BOREALIS_ICE.get().defaultBlockState();

        BlockState packedBorealisIce =
                BWGBlocks.PACKED_BOREALIS_ICE.get().defaultBlockState();

        for (int dx = -maxRadiusX; dx <= maxRadiusX; dx++) {

            for (int dz = -maxRadiusZ; dz <= maxRadiusZ; dz++) {

                int worldX = origin.getX() + dx;
                int worldZ = origin.getZ() + dz;

                int surfaceY = level.getHeight(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        worldX,
                        worldZ
                );

                double columnHeight = 0.0D;

                for (Peak peak : peaks) {

                    double relativeX =
                            (double) (dx - peak.x) / peak.width;

                    double relativeZ =
                            (double) (dz - peak.z) / peak.depth;

                    double normalizedDistance = Math.sqrt(
                            relativeX * relativeX +
                                    relativeZ * relativeZ
                    );

                    if (normalizedDistance > 1.0D) {
                        continue;
                    }

                    double falloff = MthClamp(
                            (normalizedDistance - PEAK_FLATNESS) /
                                    (1.0D - PEAK_FLATNESS)
                    );

                    double smoothFalloff =
                            falloff * falloff * (3.0D - 2.0D * falloff);

                    double contribution = peak.height *
                            Math.pow(
                                    1.0D - smoothFalloff,
                                    SHAPE_POWER
                            );

                    columnHeight = Math.max(
                            columnHeight,
                            contribution
                    );
                }

                if (columnHeight < 1.0D) {
                    continue;
                }

                int topY = surfaceY +
                        (int) Math.round(columnHeight);

                int bottomY = surfaceY - EMBED_DEPTH;

                for (int y = bottomY; y <= topY; y++) {

                    if (y < level.getMinBuildHeight() ||
                            y >= level.getMaxBuildHeight()) {
                        continue;
                    }

                    BlockPos pos = new BlockPos(
                            worldX,
                            y,
                            worldZ
                    );

                    BlockState existing = level.getBlockState(pos);

                    if (!isReplaceableTerrain(existing)) {
                        continue;
                    }

                    BlockState iceState = random.nextInt(4) == 0
                            ? borealisIce
                            : packedBorealisIce;

                    level.setBlock(pos, iceState, 2);

                    placedAny = true;
                }
            }
        }

        return placedAny;
    }

    private static double MthClamp(double value) {
        return Math.max(0.0D, Math.min(1.0D, value));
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
