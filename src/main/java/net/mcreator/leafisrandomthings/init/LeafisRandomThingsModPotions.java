/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class LeafisRandomThingsModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, LeafisRandomThingsMod.MODID);
	public static final DeferredHolder<Potion, Potion> PARALYZED = REGISTRY.register("paralyzed", () -> new Potion(new MobEffectInstance(LeafisRandomThingsModMobEffects.PARALYZE, 120, 0, true, true)));
}