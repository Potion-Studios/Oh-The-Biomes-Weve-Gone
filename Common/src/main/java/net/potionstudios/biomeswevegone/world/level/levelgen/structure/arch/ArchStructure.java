
package net.potionstudios.biomeswevegone.world.level.levelgen.structure.arch;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import corgitaco.corgilib.math.blendingfunction.BlendingFunction;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.phys.Vec3;
import net.potionstudios.biomeswevegone.util.UnsafeBoundingBox;
import net.potionstudios.biomeswevegone.world.level.levelgen.structure.BWGStructureTypes;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

public class ArchStructure extends Structure {

    public static final BoundingBox INFINITE = BoundingBox.infinite();

    private static final double MINIMUM_RADIUS_MULTIPLIER = 0.55D;
    private static final double MAXIMUM_RADIUS_MULTIPLIER = 0.85D;

    private static final double THICKNESS_MULTIPLIER = 0.5D;

    private static final double MAX_XZ_STEP_DISTANCE = 0.5D;
    private static final double MAX_3D_STEP_DISTANCE = 0.5D;

    public static final MapCodec<ArchStructure> CODEC =
            RecordCodecBuilder.mapCodec(builder ->
                    builder.group(
                            settingsCodec(builder),
                            ArchConfig.CODEC.fieldOf("config")
                                    .forGetter(archStructure -> archStructure.config)
                    ).apply(builder, ArchStructure::new)
            );

    private final ArchConfig config;

    public ArchStructure(StructureSettings settings, ArchConfig config) {
        super(settings);
        this.config = config;
    }

    @Override
    protected @NotNull Optional<GenerationStub> findGenerationPoint(
            @NotNull GenerationContext context
    ) {
        return onTopOfChunkCenter(
                context,
                Heightmap.Types.OCEAN_FLOOR,
                structurePiecesBuilder -> {

                    ChunkPos chunkPos = context.chunkPos();
                    WorldgenRandom random = context.random();

                    int blockX = chunkPos.getBlockX(random.nextInt(16));
                    int blockZ = chunkPos.getBlockZ(random.nextInt(16));

                    ChunkGenerator chunkGenerator = context.chunkGenerator();

                    int blockY = chunkGenerator.getBaseHeight(
                            blockX,
                            blockZ,
                            Heightmap.Types.OCEAN_FLOOR_WG,
                            context.heightAccessor(),
                            context.randomState()
                    );

                    int yOffset = this.config.height().sample(random);

                    BlockPos structureCenter = new BlockPos(
                            blockX,
                            blockY,
                            blockZ
                    );

                    Vec3 originVec3 = Vec3.atCenterOf(structureCenter);

                    int length = this.config.length().sample(random) / 2;

                    BlockPos offset = new BlockPos(
                            length * (random.nextBoolean() ? 1 : -1),
                            0,
                            length * (random.nextBoolean() ? 1 : -1)
                    );

                    BlockPos first = structureCenter.offset(offset);

                    first = first.atY(
                            chunkGenerator.getBaseHeight(
                                    first.getX(),
                                    first.getZ(),
                                    Heightmap.Types.OCEAN_FLOOR_WG,
                                    context.heightAccessor(),
                                    context.randomState()
                            ) - 10
                    );

                    Vec3 firstVec3 = Vec3.atCenterOf(first);

                    BlockPos second = structureCenter.subtract(offset);

                    second = second.atY(
                            chunkGenerator.getBaseHeight(
                                    second.getX(),
                                    second.getZ(),
                                    Heightmap.Types.OCEAN_FLOOR_WG,
                                    context.heightAccessor(),
                                    context.randomState()
                            ) - 10
                    );

                    Vec3 secondVec3 = Vec3.atCenterOf(second);

                    Long2ObjectOpenHashMap<UnsafeBoundingBox> generatingChunks =
                            new Long2ObjectOpenHashMap<>();

                    Consumer<BlockPos> stepAction = position ->
                            generatingChunks.computeIfAbsent(
                                    ChunkPos.asLong(position),
                                    key -> new UnsafeBoundingBox()
                            ).encapsulate(position);

                    this.config.archGeneratorConfig().generate(
                            context.seed() + structureCenter.asLong(),
                            yOffset,
                            firstVec3,
                            originVec3,
                            secondVec3,
                            INFINITE,
                            stepAction
                    );

                    BlockPos finalFirst = first;
                    BlockPos finalSecond = second;

                    generatingChunks.long2ObjectEntrySet().fastForEach(entry ->
                            structurePiecesBuilder.addPiece(
                                    new ArchPiece(
                                            entry.getValue().toBoundingBox(),
                                            structureCenter,
                                            finalFirst,
                                            finalSecond,
                                            yOffset,
                                            this.config.archGeneratorConfig(),
                                            this.config.checkedBlockPlacement()
                                    )
                            )
                    );
                }
        );
    }

    public static void between(
            Vec3 center,
            Vec3 second,
            double xzStepDistance,
            int yOffset,
            double step3dDistance,
            BlendingFunction blendingFunction,
            Consumer<BlockPos> stepAction
    ) {
        BlockPos.MutableBlockPos mutableBlockPos =
                new BlockPos.MutableBlockPos();

        if (xzStepDistance <= 0.0D || step3dDistance <= 0.0D) {
            return;
        }

        xzStepDistance = Math.min(
                xzStepDistance,
                MAX_XZ_STEP_DISTANCE
        );

        step3dDistance = Math.min(
                step3dDistance,
                MAX_3D_STEP_DISTANCE
        );

        Vec3 difference = second.subtract(center);

        double xzDistance = difference.horizontalDistance();

        if (xzDistance < 0.0001D) {
            return;
        }

        int totalSteps = Math.max(
                1,
                Mth.ceil(xzDistance / xzStepDistance)
        );

        Vec3 previous = null;

        for (int step = 0; step <= totalSteps; step++) {

            double factor = (double) step / totalSteps;

            double x = Mth.lerp(
                    factor,
                    center.x,
                    second.x
            );

            double z = Mth.lerp(
                    factor,
                    center.z,
                    second.z
            );

            double y = blendingFunction.apply(
                    1.0D - factor,
                    second.y,
                    center.y + yOffset
            );

            Vec3 current = new Vec3(x, y, z);

            if (previous == null) {

                mutableBlockPos.set(
                        Mth.floor(current.x),
                        Mth.floor(current.y),
                        Mth.floor(current.z)
                );

                stepAction.accept(mutableBlockPos.immutable());

            } else {

                between3D(
                        step3dDistance,
                        current,
                        previous,
                        mutableBlockPos,
                        stepAction
                );
            }

            previous = current;
        }
    }

    private static void between3D(
            double step3dDistance,
            Vec3 nextStepVec3,
            Vec3 stepVec3,
            BlockPos.MutableBlockPos mutableBlockPos,
            Consumer<BlockPos> stepAction
    ) {
        Vec3 difference = nextStepVec3.subtract(stepVec3);

        double distance = difference.length();

        if (distance < 0.0001D) {

            mutableBlockPos.set(
                    Mth.floor(stepVec3.x),
                    Mth.floor(stepVec3.y),
                    Mth.floor(stepVec3.z)
            );

            stepAction.accept(mutableBlockPos.immutable());
            return;
        }

        int totalSteps = Math.max(
                1,
                Mth.ceil(distance / step3dDistance)
        );

        for (int step = 0; step <= totalSteps; step++) {

            double factor = (double) step / totalSteps;

            double x = Mth.lerp(
                    factor,
                    stepVec3.x,
                    nextStepVec3.x
            );

            double y = Mth.lerp(
                    factor,
                    stepVec3.y,
                    nextStepVec3.y
            );

            double z = Mth.lerp(
                    factor,
                    stepVec3.z,
                    nextStepVec3.z
            );

            mutableBlockPos.set(
                    Mth.floor(x),
                    Mth.floor(y),
                    Mth.floor(z)
            );

            stepAction.accept(mutableBlockPos.immutable());
        }
    }

    public static void generate(
            long seed,
            double thickness,
            double frequency,
            BlockPos stepOrigin,
            BoundingBox effectedArea,
            Consumer<BlockPos> action
    ) {
        if (thickness <= 0.0D || frequency < 0.0D) {
            return;
        }

        double effectiveThickness = thickness * THICKNESS_MULTIPLIER;

        int radius = Mth.ceil(effectiveThickness);

        double thicknessSquared =
                effectiveThickness * effectiveThickness;

        boolean infinite = effectedArea.equals(INFINITE);

        if (!infinite) {

            BoundingBox expandedArea = new BoundingBox(
                    effectedArea.minX() - radius - 1,
                    effectedArea.minY() - radius - 1,
                    effectedArea.minZ() - radius - 1,
                    effectedArea.maxX() + radius + 1,
                    effectedArea.maxY() + radius + 1,
                    effectedArea.maxZ() + radius + 1
            );

            if (!expandedArea.isInside(stepOrigin)) {
                return;
            }
        }

        BlockPos.MutableBlockPos mutableBlockPos =
                new BlockPos.MutableBlockPos();

        ImprovedNoise noise = new ImprovedNoise(
                new XoroshiroRandomSource(seed)
        );

        int originX = stepOrigin.getX();
        int originY = stepOrigin.getY();
        int originZ = stepOrigin.getZ();

        for (int x = -radius; x <= radius; x++) {

            double xSquared = (double) x * x;

            for (int y = -radius; y <= radius; y++) {

                double horizontalDistanceSquared =
                        xSquared + (double) y * y;

                if (horizontalDistanceSquared > thicknessSquared) {
                    continue;
                }

                for (int z = -radius; z <= radius; z++) {

                    double distanceSquared =
                            horizontalDistanceSquared + (double) z * z;

                    if (distanceSquared > thicknessSquared) {
                        continue;
                    }

                    int worldX = originX + x;
                    int worldY = originY + y;
                    int worldZ = originZ + z;

                    if (!infinite &&
                            !effectedArea.isInside(
                                    worldX,
                                    worldY,
                                    worldZ
                            )) {
                        continue;
                    }

                    double noiseSample = (
                            noise.noise(
                                    worldX * frequency,
                                    worldY * frequency,
                                    worldZ * frequency
                            ) + 1.0D
                    ) * 0.5D;

                    double localRadius = Mth.clampedLerp(
                            effectiveThickness *
                                    MINIMUM_RADIUS_MULTIPLIER,

                            effectiveThickness *
                                    MAXIMUM_RADIUS_MULTIPLIER,

                            noiseSample
                    );

                    if (distanceSquared < localRadius * localRadius) {

                        mutableBlockPos.set(
                                worldX,
                                worldY,
                                worldZ
                        );

                        action.accept(mutableBlockPos.immutable());
                    }
                }
            }
        }
    }

    @Override
    public @NotNull StructureType<?> type() {
        return BWGStructureTypes.ARCH.get();
    }
}
