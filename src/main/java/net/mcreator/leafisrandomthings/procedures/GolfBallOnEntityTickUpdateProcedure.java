package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.resources.ResourceLocation;

public class GolfBallOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity) {
			AttributeModifier modifier = new AttributeModifier(ResourceLocation.parse("leafis_random_things:name"), 99, AttributeModifier.Operation.ADD_VALUE);
			if (!_entity.getAttribute(Attributes.MAX_HEALTH).hasModifier(modifier.id())) {
				_entity.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(modifier);
			}
		}
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 5, 255, true, false));
		if (!entity.onGround()) {
			entity.push(0, (-0.08), 0);
		}
	}
}