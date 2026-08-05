package net.mcreator.leafisrandomthings.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.leafisrandomthings.network.LeafisRandomThingsModVariables;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DashEffectProcedure {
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
		if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY)
				.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:dash")))) != 0) {
			if (!entity.onGround()) {
				if (Screen.hasShiftDown()) {
					if (entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES).dashnumber > 0) {
						entity.push((x - entity.getX() + entity.getLookAngle().x * 0.5), (y - entity.getY() + entity.getLookAngle().y + 0 * 0.5), (z - entity.getZ() + entity.getLookAngle().z * 0.5));
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")), SoundSource.PLAYERS, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")), SoundSource.PLAYERS, 1, 1, false);
							}
						}
						{
							LeafisRandomThingsModVariables.PlayerVariables _vars = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES);
							_vars.dashnumber = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES).dashnumber - 1;
							_vars.markSyncDirty();
						}
						LeafisRandomThingsMod.queueServerWork(20, () -> {
							if (entity instanceof LivingEntity _livEnt9 && _livEnt9.isFallFlying()) {
								if (entity instanceof ServerPlayer _player) {
									AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("leafis_random_things:vertical_velocity"));
									if (_adv != null) {
										AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
										if (!_ap.isDone()) {
											for (String criteria : _ap.getRemainingCriteria())
												_player.getAdvancements().award(_adv, criteria);
										}
									}
								}
							}
						});
					}
				}
			} else {
				{
					LeafisRandomThingsModVariables.PlayerVariables _vars = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES);
					_vars.dashnumber = 1;
					_vars.markSyncDirty();
				}
			}
		}
	}
}