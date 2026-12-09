package com.lololowka.mod.client;

import com.lololowka.mod.LololowkaMod;
import com.lololowka.mod.PersikEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PersikRenderer extends MobRenderer<PersikEntity, PersikModel> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "persik"), "main");
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "textures/entity/persik.png");

    public PersikRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PersikModel(ctx.bakeLayer(LAYER)), 0.3f);
    }

    @Override
    public ResourceLocation getTextureLocation(PersikEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(PersikEntity entity, PoseStack poseStack, float partialTick) {
        // Draw the 16-unit cube at half size, keeping its bottom at the same height.
        poseStack.translate(0.0f, 0.75f, 0.0f);
        poseStack.scale(0.5f, 0.5f, 0.5f);
    }
}
