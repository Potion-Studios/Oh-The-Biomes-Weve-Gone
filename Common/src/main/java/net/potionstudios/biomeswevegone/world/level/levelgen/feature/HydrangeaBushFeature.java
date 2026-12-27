
package net.potionstudios.biomeswevegone.world.level.levelgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.potionstudios.biomeswevegone.world.level.block.BWGBlocks;
import net.potionstudios.biomeswevegone.world.level.block.plants.bush.HydrangeaBushBlock;
import net.potionstudios.biomeswevegone.world.level.block.plants.bush.HydrangeaBushSection;

public class HydrangeaBushFeature extends Feature<HydrangeaBushFeature.Config> {

    public enum Config implements FeatureConfiguration {
        INSTANCE;

        public static final Codec<Config> CODEC = Codec.unit(INSTANCE);
    }

    public HydrangeaBushFeature(Codec<Config> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        boolean taller = random.nextBoolean();
        int height = taller ? 3 : 2;

        var bush = BWGBlocks.HYDRANGEA_BUSH.get();

        // Determine the bottom block state.
        BlockState bottomState = bush.defaultBlockState().setValue(
                HydrangeaBushBlock.SECTION,
                taller
                        ? HydrangeaBushSection.TALLER_BOTTOM
                        : HydrangeaBushSection.TALL_BOTTOM
        );

        // Check that the bottom block can survive.
        if (!bottomState.canSurvive(level, origin)) {
            return false;
        }

        // Make sure all positions above the ground are empty.
        for (int i = 0; i < height; i++) {
            if (!level.isEmptyBlock(origin.above(i))) {
                return false;
            }
        }

        // Place the bottom section.
        level.setBlock(origin, bottomState, 2);

        if (taller) {
            // Middle section.
            level.setBlock(
                    origin.above(),
                    bush.defaultBlockState().setValue(
                            HydrangeaBushBlock.SECTION,
                            HydrangeaBushSection.TALLER_MIDDLE
                    ),
                    2
            );

            // Top section.
            level.setBlock(
                    origin.above(2),
                    bush.defaultBlockState().setValue(
                            HydrangeaBushBlock.SECTION,
                            HydrangeaBushSection.TALLER_TOP
                    ),
                    2
            );
        } else {
            // Top section.
            level.setBlock(
                    origin.above(),
                    bush.defaultBlockState().setValue(
                            HydrangeaBushBlock.SECTION,
                            HydrangeaBushSection.TALL_TOP
                    ),
                    2
            );
        }

        return true;
    }
}
