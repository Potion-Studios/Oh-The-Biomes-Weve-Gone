package net.potionstudios.biomeswevegone.world.item.custom;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.potionstudios.biomeswevegone.world.entity.projectile.ThrownFrostAmberBottle;
import org.jetbrains.annotations.NotNull;

public class FrostedAmberBottleItem extends Item implements ProjectileItem {
	public FrostedAmberBottleItem(Properties properties) {
		super(properties);
	}

	@Override
	public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
		return super.useOn(context);
	}

	@Override
	public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand usedHand) {
		ItemStack itemStack = player.getItemInHand(usedHand);
		if (player.isShiftKeyDown()) {
			ThrownFrostAmberBottle bottle = new ThrownFrostAmberBottle(level, player);
			bottle.setItem(itemStack.copyWithCount(1));
			bottle.shootFromRotation(player, player.getXRot(), player.getYRot(), -20.0F, 0.7F, 1.0F);
			if (!level.isClientSide()) {
				level.addFreshEntity(bottle);
			}
			player.playSound(SoundEvents.SPLASH_POTION_THROW, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
			if (!player.getAbilities().instabuild) {
				itemStack.shrink(1);
			}
			return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
		}

		player.startUsingItem(usedHand);
		return InteractionResultHolder.consume(itemStack);
	}

	@Override
	public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity entity) {
		return 32;
	}

	@Override
	public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) {
		return UseAnim.DRINK;
	}

	@Override
	public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity) {
		if (!level.isClientSide()) {
			applyEffects(entity);
		}

		if (entity.hasInfiniteMaterials()) {
			return stack;
		}

		stack.shrink(1);
		ItemStack glassBottle = new ItemStack(Items.GLASS_BOTTLE);
		if (stack.isEmpty()) {
			return glassBottle;
		}
		if (entity instanceof Player player && !player.getInventory().add(glassBottle)) {
			player.drop(glassBottle, false);
		}
		return stack;
	}

	public static void applyEffects(LivingEntity entity) {
		entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 8 * 20));
		if (entity.canFreeze()) {
			entity.setTicksFrozen(entity.getTicksRequiredToFreeze() + 2 * 25 * 20);
		}
	}

	@Override
	public @NotNull Projectile asProjectile(@NotNull Level level, @NotNull Position pos, @NotNull ItemStack stack, @NotNull Direction direction) {
		ThrownFrostAmberBottle bottle = new ThrownFrostAmberBottle(level, pos.x(), pos.y(), pos.z());
		bottle.setItem(stack.copyWithCount(1));
		return bottle;
	}
}
