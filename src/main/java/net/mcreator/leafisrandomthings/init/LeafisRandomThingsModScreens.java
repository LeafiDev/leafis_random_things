/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.leafisrandomthings.client.gui.TransmutationScreen;

@EventBusSubscriber(Dist.CLIENT)
public class LeafisRandomThingsModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(LeafisRandomThingsModMenus.TRANSMUTATION.get(), TransmutationScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}