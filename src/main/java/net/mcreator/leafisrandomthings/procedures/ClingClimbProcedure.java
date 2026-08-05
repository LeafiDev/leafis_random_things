package net.mcreator.leafisrandomthings.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ClingClimbProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY)
				.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:cling")))) != 0) {
			if (entity.isShiftKeyDown()) {
				if (!((world.getBlockState(BlockPos.containing(entity.getX() + entity.getLookAngle().x * 1, y - 0, entity.getZ() + entity.getLookAngle().z * 1))).getBlock() == Blocks.AIR)) {
					if (!((world.getBlockState(BlockPos.containing(entity.getX() + entity.getLookAngle().x * 1, y - 0, entity.getZ() + entity.getLookAngle().z * 1))).getBlock() == Blocks.VOID_AIR)) {
						if (!((world.getBlockState(BlockPos.containing(entity.getX() + entity.getLookAngle().x * 1, y - 0, entity.getZ() + entity.getLookAngle().z * 1))).getBlock() == Blocks.CAVE_AIR)) {
							entity.setDeltaMovement(new Vec3(0, 0, 0));
							entity.fallDistance = 0;
							if (entity.getXRot() <= -35) {
								if (entity instanceof ServerPlayer _player) {
									AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("leafis_random_things:climb"));
									if (_adv != null) {
										AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
										if (!_ap.isDone()) {
											for (String criteria : _ap.getRemainingCriteria())
												_player.getAdvancements().award(_adv, criteria);
										}
									}
								}
								entity.setDeltaMovement(new Vec3(0, 0.2, 0));
							}
							if (entity.getXRot() >= 35) {
								if (entity instanceof ServerPlayer _player) {
									AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("leafis_random_things:climb"));
									if (_adv != null) {
										AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
										if (!_ap.isDone()) {
											for (String criteria : _ap.getRemainingCriteria())
												_player.getAdvancements().award(_adv, criteria);
										}
									}
								}
								entity.setDeltaMovement(new Vec3(0, (-0.2), 0));
							}
						}
					}
				}
			}
		}
	}
}