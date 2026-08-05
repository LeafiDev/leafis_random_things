package net.mcreator.leafisrandomthings.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.leafisrandomthings.entity.GolfBallEntity;
import net.mcreator.leafisrandomthings.client.model.Modelbullet;

import com.mojang.blaze3d.vertex.PoseStack;

public class GolfBallRenderer extends MobRenderer<GolfBallEntity, Modelbullet<GolfBallEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("leafis_random_things:textures/entities/texture.png");

	public GolfBallRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbullet<GolfBallEntity>(context.bakeLayer(Modelbullet.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(GolfBallEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(0.4f, 0.4f, 0.4f);
	}

	@Override
	public ResourceLocation getTextureLocation(GolfBallEntity entity) {
		return entityTexture;
	}
}