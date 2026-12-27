package net.potionstudios.biomeswevegone.world.level.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.MossBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.NotNull;

public class BWGMossBlock extends MossBlock {
    private final ResourceKey<ConfiguredFeature<?, ?>> feature;

    public BWGMossBlock(Properties properties, ResourceKey<ConfiguredFeature<?, ?>> feature) {
        super(properties);
        this.feature = feature;
    }

    @Override
    public void performBonemeal(@NotNull ServerLevel level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
        level.registryAccess().registry(Registries.CONFIGURED_FEATURE).flatMap((registry) -> registry.getHolder(feature)).ifPresent((reference) -> reference.value().place(level, level.getChunkSource().getGenerator(), random, pos.above()));
    }
}
