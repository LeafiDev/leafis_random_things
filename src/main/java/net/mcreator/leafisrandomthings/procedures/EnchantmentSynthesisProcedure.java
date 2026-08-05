package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.leafisrandomthings.network.LeafisRandomThingsModVariables;
import net.mcreator.leafisrandomthings.init.LeafisRandomThingsModMenus;

public class EnchantmentSynthesisProcedure {
	public static boolean execute(Entity entity, ItemStack dependency0, ItemStack dependency1) {
		if (entity == null)
			return false;
		{
			LeafisRandomThingsModVariables.PlayerVariables _vars = entity.getData(LeafisRandomThingsModVariables.PLAYER_VARIABLES);
			_vars.ValidRecipe = false;
			_vars.markSyncDirty();
		}
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == dependency0.getItem()) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == dependency1.getItem()) {
				return true;
			}
		}
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == dependency1.getItem()) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu6 ? _menu6.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == dependency0.getItem()) {
				return true;
			}
		}
		return false;
	}
}