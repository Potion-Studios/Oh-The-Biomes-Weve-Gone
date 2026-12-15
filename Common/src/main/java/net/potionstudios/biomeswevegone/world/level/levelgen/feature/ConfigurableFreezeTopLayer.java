package net.potionstudios.biomeswevegone.world.level.levelgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowyDirtBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class ConfigurableFreezeTopLayer extends Feature<ConfigurableFreezeTopLayer.Config> {


    public ConfigurableFreezeTopLayer(Codec<ConfigurableFreezeTopLayer.Config> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<ConfigurableFreezeTopLayer.Config> context) {
        WorldGenLevel worldGenLevel = context.level();
        BlockPos blockPos = context.origin();
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos mutableBlockPos2 = new BlockPos.MutableBlockPos();

        Config config = context.config();

        BlockStateProvider ice = config.ice();

        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                int k = blockPos.getX() + i;
                int l = blockPos.getZ() + j;
                int m = worldGenLevel.getHeight(Heightmap.Types.MOTION_BLOCKING, k, l);
                mutableBlockPos.set(k, m, l);
                mutableBlockPos2.set(mutableBlockPos).move(Direction.DOWN, 1);
                Biome biome = worldGenLevel.getBiome(mutableBlockPos).value();
                if (biome.shouldFreeze(worldGenLevel, mutableBlockPos2, false)) {

                    int worldX = k;
                    int worldZ = l;

                    // Determine whether this position belongs to a custom ice ribbon.
                    if (isIceRibbon(worldX, worldZ)) {

                        BlockState customIce = ice.getState(
                                context.random(),
                                mutableBlockPos2
                        );

                        worldGenLevel.setBlock(
                                mutableBlockPos2,
                                customIce,
                                2
                        );

                    } else {

                        worldGenLevel.setBlock(
                                mutableBlockPos2,
                                Blocks.ICE.defaultBlockState(),
                                2
                        );
                    }
                }
            }
        }

        return true;
    }

    // Distance between individual ice ribbons.
    private static final double RIBBON_SPACING = 20.0;

    // Controls how wide the ribbons are.
    private static final double RIBBON_WIDTH = 3.5;

    // Controls how dramatically the ribbons curve.
    private static final double CURVE_STRENGTH = 14.0;

    // Controls the frequency of the curves.
    private static final double CURVE_FREQUENCY = 0.065;

    // Determines whether a position belongs to a custom ice ribbon.
    private static boolean isIceRibbon(int x, int z) {

        double curve =
                CURVE_STRENGTH * Math.sin(z * CURVE_FREQUENCY)
                        + 3.0 * Math.sin(z * 0.11 + 1.5)
                        + 2.0 * Math.sin(z * 0.015);

        double warpedX = x + curve;

        double distance = Math.abs(
                (warpedX + RIBBON_SPACING / 2.0)
                        % RIBBON_SPACING
                        - RIBBON_SPACING / 2.0
        );

        double widthVariation =
                1.0 * Math.sin(x * 0.12 + z * 0.08)
                        + 0.5 * Math.sin(x * 0.25 - z * 0.15);

        double finalWidth = RIBBON_WIDTH + widthVariation;

        return distance < finalWidth;
    }

    public record Config(BlockStateProvider ice, BlockStateProvider snow) implements FeatureConfiguration {
        public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        BlockStateProvider.CODEC.fieldOf("ice").forGetter(Config::ice),
                        BlockStateProvider.CODEC.fieldOf("snow").forGetter(Config::snow)

                ).apply(instance, Config::new)

        );
    }
}
