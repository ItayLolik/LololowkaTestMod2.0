package com.lololowka.mod.client;

import com.lololowka.mod.LololowkaMod;
import com.lololowka.mod.SentinelEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SentinelRenderer extends HumanoidMobRenderer<SentinelEntity, HumanoidModel<SentinelEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "textures/entity/sentinel.png");

    public SentinelRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(SentinelEntity entity) {
        return TEXTURE;
    }
}
