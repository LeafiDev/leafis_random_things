package net.mcreator.leafisrandomthings.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.leafisrandomthings.world.inventory.TransmutationMenu;
import net.mcreator.leafisrandomthings.network.TransmutationButtonMessage;
import net.mcreator.leafisrandomthings.init.LeafisRandomThingsModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class TransmutationScreen extends AbstractContainerScreen<TransmutationMenu> implements LeafisRandomThingsModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_synthesize;
	private static final ResourceLocation BACKGROUND = ResourceLocation.parse("leafis_random_things:textures/screens/transmutation.png");
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("leafis_random_things:textures/screens/arrow.png");
	private static final ResourceLocation IMAGE_1 = ResourceLocation.parse("leafis_random_things:textures/screens/arrow.png");

	public TransmutationScreen(TransmutationMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 172;
		this.imageHeight = 150;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(IMAGE_0, this.leftPos + 30, this.topPos + 19, 0, 0, 22, 15, 22, 15);
		guiGraphics.blit(IMAGE_1, this.leftPos + 99, this.topPos + 19, 0, 0, 22, 15, 22, 15);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		button_synthesize = Button.builder(Component.translatable("gui.leafis_random_things.transmutation.button_synthesize"), e -> {
			int x = TransmutationScreen.this.x;
			int y = TransmutationScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new TransmutationButtonMessage(0, x, y, z));
				TransmutationButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 92, this.topPos + 51, 75, 20).build();
		this.addRenderableWidget(button_synthesize);
	}
}