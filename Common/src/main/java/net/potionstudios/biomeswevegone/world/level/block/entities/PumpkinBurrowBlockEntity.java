package net.potionstudios.biomeswevegone.world.level.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.potionstudios.biomeswevegone.world.entity.pumpkinwarden.PumpkinWarden;
import net.potionstudios.biomeswevegone.world.entity.schedule.BWGSchedule;
import net.potionstudios.biomeswevegone.world.level.block.custom.PumpkinBurrowBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PumpkinBurrowBlockEntity extends BlockEntity {
    private static final List<String> IGNORED_TAGS = List.of(
            "Air",
            "ArmorDropChances",
            "ArmorItems",
            "CanPickUpLoot",
            "DeathTime",
            "FallDistance",
            "FallFlying",
            "Fire",
            "HandDropChances",
            "Hiding",
            "HurtByTimestamp",
            "HurtTime",
            "LeftHanded",
            "Motion",
            "OnGround",
            "PortalCooldown",
            "Pos",
            "Rotation",
            "UUID"
    );
    public Occupant stored = Occupant.EMPTY;
    public PumpkinBurrowBlockEntity(BlockPos pos, BlockState blockState) {
        super(BWGBlockEntityType.PUMPKIN_BURROW.get(), pos, blockState);
    }

    public void addOccupant(LivingEntity occupant) {
        if (isEmpty()) {
            occupant.stopRiding();
            occupant.ejectPassengers();
            occupant.setSleepingPos(getBlockPos());
            stored = Occupant.of(occupant);
            occupant.discard();
            if (getLevel() != null)
                getLevel().setBlockAndUpdate(getBlockPos(), getBlockState().setValue(PumpkinBurrowBlock.OCCUPIED, true));
            super.setChanged();
        }
    }

    public boolean isEmpty() {
        return stored.equals(Occupant.EMPTY);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        if (tag.contains("occupant"))
            stored = new Occupant(tag.getCompound("occupant"));
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("occupant", stored.entityData);
    }

    public void emptyOccupant(Level level) {
        if (!isEmpty()) {
            Entity entity = stored.createEntity(level);
            if (entity instanceof PumpkinWarden pumpkinWarden) {
                pumpkinWarden.setPos(getBlockPos().getX() + 0.5, getBlockPos().getY(), getBlockPos().getZ() + 0.5);
                pumpkinWarden.stopSleeping();
                stored = Occupant.EMPTY;
                level.setBlockAndUpdate(getBlockPos(), getBlockState().setValue(PumpkinBurrowBlock.OCCUPIED, false));
                level.gameEvent(GameEvent.BLOCK_CHANGE, getBlockPos(), GameEvent.Context.of(entity, getBlockState()));
                level.addFreshEntity(pumpkinWarden);
            }
        }
    }

    private static void removeIgnoredTags(CompoundTag tag) {
        IGNORED_TAGS.forEach(tag::remove);
    }

    public record Occupant(CompoundTag entityData) {

        public static final Occupant EMPTY = new Occupant(new CompoundTag());

        public Occupant {
            removeIgnoredTags(entityData);
        }

        public static Occupant of(Entity entity) {
            CompoundTag compoundTag = new CompoundTag();
            entity.save(compoundTag);
            removeIgnoredTags(compoundTag);
            return new Occupant(compoundTag);
        }

        @Nullable
        public Entity createEntity(Level level) {
            CompoundTag compoundTag = entityData.copy();
            return EntityType.loadEntityRecursive(compoundTag, level, entityx -> entityx);
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PumpkinBurrowBlockEntity blockEntity) {
        if (!blockEntity.isEmpty() && level.getRandom().nextBoolean() && !BWGSchedule.PUMPKIN_WARDEN.get().getActivityAt((int) level.getDayTime()).equals(Activity.REST)) {
            Entity entity = blockEntity.stored.createEntity(level);
            if (entity instanceof PumpkinWarden pumpkinWarden) {
                Direction direction = state.getValue(PumpkinBurrowBlock.FACING);
                BlockPos blockPos = pos.relative(direction);
                if (level.getBlockState(blockPos).getCollisionShape(level, blockPos).isEmpty()) {
                    pumpkinWarden.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);
                    pumpkinWarden.stopSleeping();
                    pumpkinWarden.getBrain().setMemory(MemoryModuleType.HOME, GlobalPos.of(level.dimension(), pos));
                    level.addFreshEntity(pumpkinWarden);
                    blockEntity.stored = Occupant.EMPTY;
                    level.setBlockAndUpdate(pos, state.setValue(PumpkinBurrowBlock.OCCUPIED, false));
                }
            }
        }
    }
}
