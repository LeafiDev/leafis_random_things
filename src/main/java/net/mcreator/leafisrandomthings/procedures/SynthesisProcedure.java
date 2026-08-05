package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.leafisrandomthings.init.LeafisRandomThingsModMenus;
import net.mcreator.leafisrandomthings.init.LeafisRandomThingsModItems;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class SynthesisProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.GOLDEN_CARROT), new ItemStack(Items.WATER_BUCKET))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack1 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack1.setCount(1);
				_menu.getSlots().get(3).set(_setstack1);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.AQUA_AFFINITY), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.SPIDER_EYE), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack6 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu5 ? _menu5.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack6.setCount(1);
				_menu.getSlots().get(3).set(_setstack6);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu7 ? _menu7.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BANE_OF_ARTHROPODS), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.SLIME_BALL), new ItemStack(Blocks.COBWEB))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack10 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu9 ? _menu9.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack10.setCount(1);
				_menu.getSlots().get(3).set(_setstack10);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu11 ? _menu11.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BINDING_CURSE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.TNT), new ItemStack(Blocks.OBSIDIAN))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack14 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu13 ? _menu13.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack14.setCount(1);
				_menu.getSlots().get(3).set(_setstack14);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu15 ? _menu15.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BLAST_PROTECTION), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.TRIPWIRE_HOOK), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack19 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu18 ? _menu18.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack19.setCount(1);
				_menu.getSlots().get(3).set(_setstack19);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu20 ? _menu20.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BREACH), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.LIGHTNING_ROD), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack24 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu23 ? _menu23.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack24.setCount(1);
				_menu.getSlots().get(3).set(_setstack24);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu25 ? _menu25.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.CHANNELING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ANVIL), new ItemStack(Items.WIND_CHARGE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack28 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu27 ? _menu27.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack28.setCount(1);
				_menu.getSlots().get(3).set(_setstack28);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu29 ? _menu29.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.DENSITY), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.COD), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack33 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu32 ? _menu32.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack33.setCount(1);
				_menu.getSlots().get(3).set(_setstack33);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu34 ? _menu34.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.DEPTH_STRIDER), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.SHIELD), new ItemStack(Items.WOODEN_AXE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack37 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu36 ? _menu36.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack37.setCount(1);
				_menu.getSlots().get(3).set(_setstack37);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu38 ? _menu38.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FEATHER), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack42 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu41 ? _menu41.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack42.setCount(1);
				_menu.getSlots().get(3).set(_setstack42);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu43 ? _menu43.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FEATHER_FALLING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FLINT_AND_STEEL), new ItemStack(Items.ARROW))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack46 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu45 ? _menu45.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack46.setCount(1);
				_menu.getSlots().get(3).set(_setstack46);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu47 ? _menu47.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FLAME), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.CHEST), new ItemStack(Items.GOLD_NUGGET))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack50 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu49 ? _menu49.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack50.setCount(1);
				_menu.getSlots().get(3).set(_setstack50);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu51 ? _menu51.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ICE), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack55 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu54 ? _menu54.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack55.setCount(1);
				_menu.getSlots().get(3).set(_setstack55);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu56 ? _menu56.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FROST_WALKER), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.LAVA_BUCKET), new ItemStack(Items.STICK))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack59 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu58 ? _menu58.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack59.setCount(1);
				_menu.getSlots().get(3).set(_setstack59);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu60 ? _menu60.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.LAVA_BUCKET), new ItemStack(Items.SHIELD))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack63 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu62 ? _menu62.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack63.setCount(1);
				_menu.getSlots().get(3).set(_setstack63);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu64 ? _menu64.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_PROTECTION), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FISHING_ROD), new ItemStack(Items.COD))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack67 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu66 ? _menu66.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack67.setCount(1);
				_menu.getSlots().get(3).set(_setstack67);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu68 ? _menu68.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.IMPALING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ENDER_CHEST), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack72 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu71 ? _menu71.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack72.setCount(1);
				_menu.getSlots().get(3).set(_setstack72);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu73 ? _menu73.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.INFINITY), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.WIND_CHARGE), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack77 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu76 ? _menu76.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack77.setCount(1);
				_menu.getSlots().get(3).set(_setstack77);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu78 ? _menu78.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.CHORUS_FRUIT), new ItemStack(Blocks.CHEST))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack81 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu80 ? _menu80.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack81.setCount(1);
				_menu.getSlots().get(3).set(_setstack81);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu82 ? _menu82.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOOTING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.SLIME_BLOCK), new ItemStack(Items.BOW))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack85 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu84 ? _menu84.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack85.setCount(1);
				_menu.getSlots().get(3).set(_setstack85);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu86 ? _menu86.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOYALTY), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.HEART_OF_THE_SEA), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack90 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu89 ? _menu89.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack90.setCount(1);
				_menu.getSlots().get(3).set(_setstack90);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu91 ? _menu91.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUCK_OF_THE_SEA), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.CARROT_ON_A_STICK), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack95 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu94 ? _menu94.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack95.setCount(1);
				_menu.getSlots().get(3).set(_setstack95);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu96 ? _menu96.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LURE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.EXPERIENCE_BOTTLE), new ItemStack(Items.GOLDEN_APPLE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack99 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu98 ? _menu98.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack99.setCount(1);
				_menu.getSlots().get(3).set(_setstack99);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu100 ? _menu100.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MENDING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.STONECUTTER), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack104 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu103 ? _menu103.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack104.setCount(1);
				_menu.getSlots().get(3).set(_setstack104);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu105 ? _menu105.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MULTISHOT), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.PHANTOM_MEMBRANE), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack109 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu108 ? _menu108.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack109.setCount(1);
				_menu.getSlots().get(3).set(_setstack109);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu110 ? _menu110.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PIERCING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.PISTON), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack114 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu113 ? _menu113.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack114.setCount(1);
				_menu.getSlots().get(3).set(_setstack114);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu115 ? _menu115.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.POWER), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.SHIELD), new ItemStack(Items.ARROW))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack118 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu117 ? _menu117.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack118.setCount(1);
				_menu.getSlots().get(3).set(_setstack118);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu119 ? _menu119.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROJECTILE_PROTECTION), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.SHIELD), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack123 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu122 ? _menu122.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack123.setCount(1);
				_menu.getSlots().get(3).set(_setstack123);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu124 ? _menu124.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.STICK), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack128 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu127 ? _menu127.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack128.setCount(1);
				_menu.getSlots().get(3).set(_setstack128);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu129 ? _menu129.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PUNCH), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.RABBIT_FOOT), new ItemStack(Items.BOW))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack132 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu131 ? _menu131.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack132.setCount(1);
				_menu.getSlots().get(3).set(_setstack132);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu133 ? _menu133.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.QUICK_CHARGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.COD), new ItemStack(Items.SALMON))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack136 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu135 ? _menu135.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack136.setCount(1);
				_menu.getSlots().get(3).set(_setstack136);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu137 ? _menu137.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RESPIRATION), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.WIND_CHARGE), new ItemStack(Items.ARROW))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack140 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu139 ? _menu139.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack140.setCount(1);
				_menu.getSlots().get(3).set(_setstack140);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu141 ? _menu141.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RIPTIDE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.PAPER), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack145 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu144 ? _menu144.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack145.setCount(1);
				_menu.getSlots().get(3).set(_setstack145);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu146 ? _menu146.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SHARPNESS), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FEATHER), new ItemStack(Items.PAPER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack149 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu148 ? _menu148.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack149.setCount(1);
				_menu.getSlots().get(3).set(_setstack149);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu150 ? _menu150.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ZOMBIE_HEAD), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack154 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu153 ? _menu153.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack154.setCount(1);
				_menu.getSlots().get(3).set(_setstack154);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu155 ? _menu155.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SMITE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.SOUL_SAND), new ItemStack(Items.SOUL_TORCH))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack158 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu157 ? _menu157.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack158.setCount(1);
				_menu.getSlots().get(3).set(_setstack158);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu159 ? _menu159.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SOUL_SPEED), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.WOODEN_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack162 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu161 ? _menu161.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack162.setCount(1);
				_menu.getSlots().get(3).set(_setstack162);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu163 ? _menu163.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.STONE_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack166 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu165 ? _menu165.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack166.setCount(1);
				_menu.getSlots().get(3).set(_setstack166);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu167 ? _menu167.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.IRON_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack170 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu169 ? _menu169.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack170.setCount(1);
				_menu.getSlots().get(3).set(_setstack170);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu171 ? _menu171.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.GOLDEN_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack174 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu173 ? _menu173.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack174.setCount(1);
				_menu.getSlots().get(3).set(_setstack174);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu175 ? _menu175.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.DIAMOND_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack178 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu177 ? _menu177.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack178.setCount(1);
				_menu.getSlots().get(3).set(_setstack178);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu179 ? _menu179.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.NETHERITE_SWORD), new ItemStack(Blocks.OBSERVER))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack182 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu181 ? _menu181.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack182.setCount(1);
				_menu.getSlots().get(3).set(_setstack182);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu183 ? _menu183.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FEATHER), new ItemStack(Blocks.OAK_TRAPDOOR))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack186 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu185 ? _menu185.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack186.setCount(1);
				_menu.getSlots().get(3).set(_setstack186);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu187 ? _menu187.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWIFT_SNEAK), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.CACTUS), ItemStack.EMPTY)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack191 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu190 ? _menu190.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack191.setCount(1);
				_menu.getSlots().get(3).set(_setstack191);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu192 ? _menu192.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.THORNS), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ENDER_CHEST), new ItemStack(Blocks.OBSIDIAN))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack195 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu194 ? _menu194.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack195.setCount(1);
				_menu.getSlots().get(3).set(_setstack195);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu196 ? _menu196.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.ENDER_CHEST), new ItemStack(Blocks.OBSIDIAN))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack199 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu198 ? _menu198.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack199.setCount(1);
				_menu.getSlots().get(3).set(_setstack199);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu200 ? _menu200.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.PHANTOM_MEMBRANE), new ItemStack(Blocks.GLASS))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack203 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu202 ? _menu202.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack203.setCount(1);
				_menu.getSlots().get(3).set(_setstack203);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu204 ? _menu204.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.VANISHING_CURSE), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FEATHER), new ItemStack(Items.WIND_CHARGE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack207 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu206 ? _menu206.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack207.setCount(1);
				_menu.getSlots().get(3).set(_setstack207);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu208 ? _menu208.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.WIND_BURST), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.COBBLESTONE), new ItemStack(Blocks.COBBLESTONE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack211 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu210 ? _menu210.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack211.setCount(1);
				_menu.getSlots().get(3).set(_setstack211);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu212 ? _menu212.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:cling"))), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FEATHER), new ItemStack(Items.WIND_CHARGE))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
				ItemStack _setstack215 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu214 ? _menu214.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
				_setstack215.setCount(1);
				_menu.getSlots().get(3).set(_setstack215);
				_player.containerMenu.broadcastChanges();
			}
			(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu216 ? _menu216.getSlots().get(3).getItem() : ItemStack.EMPTY)
					.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("leafis_random_things:moon_shoes"))), 1);
			CompleteSynthesisProcedure.execute(entity);
		}
		LeafisRandomThingsMod.LOGGER.info("starting item forms");
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.BLACK_STAINED_GLASS_PANE), ItemStack.EMPTY)) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu219 ? _menu219.getSlots().get(0).getItem() : ItemStack.EMPTY)
					.getItem() == LeafisRandomThingsModItems.GLASSES_HELMET.get()) {
				if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
					ItemStack _setstack221 = new ItemStack(LeafisRandomThingsModItems.GLASSES_MLG_HELMET.get()).copy();
					_setstack221.setCount(1);
					_menu.getSlots().get(3).set(_setstack221);
					_player.containerMenu.broadcastChanges();
				}
				CompleteSynthesisProcedure.execute(entity);
			}
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Blocks.GLASS_PANE), ItemStack.EMPTY)) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu223 ? _menu223.getSlots().get(0).getItem() : ItemStack.EMPTY)
					.getItem() == LeafisRandomThingsModItems.GLASSES_MLG_HELMET.get()) {
				if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
					ItemStack _setstack225 = new ItemStack(LeafisRandomThingsModItems.GLASSES_HELMET.get()).copy();
					_setstack225.setCount(1);
					_menu.getSlots().get(3).set(_setstack225);
					_player.containerMenu.broadcastChanges();
				}
				CompleteSynthesisProcedure.execute(entity);
			}
		}
		if (EnchantmentSynthesisProcedure.execute(entity, new ItemStack(Items.FLINT_AND_STEEL), ItemStack.EMPTY)) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu227 ? _menu227.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem() == Items.STICK) {
				if (entity instanceof Player _player && _player.containerMenu instanceof LeafisRandomThingsModMenus.MenuAccessor _menu) {
					ItemStack _setstack229 = new ItemStack(Items.BLAZE_ROD).copy();
					_setstack229.setCount(1);
					_menu.getSlots().get(3).set(_setstack229);
					_player.containerMenu.broadcastChanges();
				}
				CompleteSynthesisProcedure.execute(entity);
			}
		}
	}
}