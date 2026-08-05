/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.leafisrandomthings.client.renderer.GolfBallRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class LeafisRandomThingsModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(LeafisRandomThingsModEntities.GOLF_BALL.get(), GolfBallRenderer::new);
	}
}