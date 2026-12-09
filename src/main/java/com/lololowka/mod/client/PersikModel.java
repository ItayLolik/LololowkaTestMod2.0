package com.lololowka.mod.client;

import com.lololowka.mod.PersikEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;

/** Raya Prime: a floating cube (16x16x16, drawn at half size by the renderer). */
public class PersikModel extends EntityModel<PersikEntity> {
    private final ModelPart root, body;

    public PersikModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8f, -16f, -8f, 16f, 16f, 16f),
                PartPose.offset(0f, 22f, 0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(PersikEntity e, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        body.y = 22f + Mth.sin(ageInTicks * 0.15f) * 1.5f;
        body.zRot = Mth.sin(ageInTicks * 0.1f) * 0.05f;
        body.xRot = headPitch * ((float) Math.PI / 180f) * 0.4f;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
