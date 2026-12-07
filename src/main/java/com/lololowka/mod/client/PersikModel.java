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
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** P.E.R.S.I.K: a little framed screen with a face, two horns and small flapping side arms. */
public class PersikModel extends EntityModel<PersikEntity> {
    private final ModelPart root, body, wingL, wingR;

    public PersikModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.wingL = body.getChild("wing_l");
        this.wingR = body.getChild("wing_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();

        PartDefinition bodyDef = rootDef.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5f, -10f, -2f, 10f, 10f, 4f),
                PartPose.offset(0f, 20f, 0f));

        bodyDef.addOrReplaceChild("horn_l",
                CubeListBuilder.create().texOffs(30, 0).addBox(-1f, -3f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(3f, -10f, 0f, 0f, 0f, 0.25f));
        bodyDef.addOrReplaceChild("horn_r",
                CubeListBuilder.create().texOffs(30, 0).mirror().addBox(-1f, -3f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(-3f, -10f, 0f, 0f, 0f, -0.25f));

        bodyDef.addOrReplaceChild("wing_l",
                CubeListBuilder.create().texOffs(0, 20).addBox(0f, -0.5f, -2f, 4f, 1f, 4f),
                PartPose.offset(5f, -5f, 0f));
        bodyDef.addOrReplaceChild("wing_r",
                CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-4f, -0.5f, -2f, 4f, 1f, 4f),
                PartPose.offset(-5f, -5f, 0f));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(PersikEntity e, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float flap = Mth.cos(ageInTicks * 1.3f) * 0.5f;
        wingL.zRot = -(0.2f + flap);
        wingR.zRot = 0.2f + flap;
        body.y = 20f + Mth.sin(ageInTicks * 0.15f) * 1.2f;
        body.xRot = headPitch * ((float) Math.PI / 180f) * 0.5f;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
