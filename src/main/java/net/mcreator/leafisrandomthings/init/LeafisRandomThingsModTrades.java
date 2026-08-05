/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.npc.VillagerProfession;

@EventBusSubscriber
public class LeafisRandomThingsModTrades {
	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.WEAPONSMITH) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.DIAMOND, 60), new ItemStack(LeafisRandomThingsModItems.GLASSES_MLG_HELMET.get()), new ItemStack(LeafisRandomThingsModItems.EARL_TOOL.get()), 1, 999, 1f));
		}
	}
}