package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.leafisrandomthings.network.LeafisRandomThingsModVariables;

public class DJumpEffectProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY)
				.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:air_jump")))) != 0) {
			if (!entity.onGround()) {
				if (entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES).jumpnumber > 0) {
					entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x()), 0, (entity.getDeltaMovement().z())));
					entity.push(0, 0.5, 0);
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.step")), SoundSource.PLAYERS, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.step")), SoundSource.PLAYERS, 1, 1, false);
						}
					}
					{
						LeafisRandomThingsModVariables.PlayerVariables _vars = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES);
						_vars.jumpnumber = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES).jumpnumber - 1;
						_vars.markSyncDirty();
					}
				}
			} else {
				{
					LeafisRandomThingsModVariables.PlayerVariables _vars = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES);
					_vars.jumpnumber = (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY)
							.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:air_jump"))));
					_vars.markSyncDirty();
				}
			}
		}
	}
}