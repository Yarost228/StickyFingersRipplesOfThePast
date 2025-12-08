package com.hk47bot.rotp_stfn.client;

import com.github.standobyte.jojo.util.general.MathUtil;
import com.hk47bot.rotp_stfn.entity.bodypart.BodyPartEntity;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingRenderer;
import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Matrix4f;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.vector.Vector3f;
import net.minecraft.world.LightType;

public class HumanoidUtil<T extends LivingEntity> {

    public static void renderPart(BodyPartEntity bodyPart, ModelRenderer part, MatrixStack matrixStack, IRenderTypeBuffer buffer, ResourceLocation texture, int packedLight, float partialTick, boolean shouldRotate, float x, float y, float z) {
        part.visible = false;
        ModelRenderer copy = part.createShallowCopy();
        copy.cubes = part.cubes;
        copy.children = part.children;
        if (shouldRotate) {
            copy.xRot = -90 * MathUtil.DEG_TO_RAD;
        } else {
            copy.xRot = 0;
        }
        copy.yRot = bodyPart.yRot * MathUtil.DEG_TO_RAD;
        copy.zRot = 0;
        copy.setPos(x, y, z);
        copy.render(matrixStack, buffer.getBuffer(RenderType.entityCutout(texture)), packedLight, LivingRenderer.getOverlayCoords(bodyPart.getOwner(), 0));

    }

    public static <E extends Entity> void renderLeash(BodyPartEntity bodyPart, float partialTick, MatrixStack matrixStack, IRenderTypeBuffer buffer, E ropeHolder) {
        matrixStack.pushPose();
        Vector3d vector3d = ropeHolder.getRopeHoldPosition(partialTick);
        double d0 = (double) (MathHelper.lerp(partialTick, bodyPart.yBodyRot, bodyPart.yBodyRotO) * ((float) Math.PI / 180F)) + (Math.PI / 2D);
        Vector3d vector3d1 = bodyPart.getLeashOffset().subtract(0, bodyPart.getEyeHeight() * 0.75F, 0);
        double d1 = Math.cos(d0) * vector3d1.z + Math.sin(d0) * vector3d1.x;
        double d2 = Math.sin(d0) * vector3d1.z - Math.cos(d0) * vector3d1.x;
        double d3 = MathHelper.lerp(partialTick, bodyPart.xo, bodyPart.getX()) + d1;
        double d4 = MathHelper.lerp(partialTick, bodyPart.yo, bodyPart.getY()) + vector3d1.y;
        double d5 = MathHelper.lerp(partialTick, bodyPart.zo, bodyPart.getZ()) + d2;
        matrixStack.mulPose(Vector3f.XP.rotationDegrees(180));
        matrixStack.translate(d1, vector3d1.y, d2);
        float f = (float) (vector3d.x - d3);
        float f1 = (float) (vector3d.y - d4);
        float f2 = (float) (vector3d.z - d5);
        IVertexBuilder ivertexbuilder = buffer.getBuffer(RenderType.leash());
        Matrix4f matrix4f = matrixStack.last().pose();
        float f4 = MathHelper.fastInvSqrt(f * f + f2 * f2) * 0.025F / 2.0F;
        float f5 = f2 * f4;
        float f6 = f * f4;
        BlockPos blockpos = new BlockPos(bodyPart.getEyePosition(partialTick));
        BlockPos blockpos1 = new BlockPos(ropeHolder.getEyePosition(partialTick));
        int i = HumanoidUtil.getBlockLightLevel(bodyPart, blockpos);
        int j = HumanoidUtil.getBlockLightLevel(ropeHolder, blockpos1);
        int k = bodyPart.level.getBrightness(LightType.SKY, blockpos);
        int l = bodyPart.level.getBrightness(LightType.SKY, blockpos1);
        renderSide(ivertexbuilder, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.025F, f5, f6);
        renderSide(ivertexbuilder, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.025F, f5, f6);
        matrixStack.popPose();
    }

    public static int getBlockLightLevel(Entity p_225624_1_, BlockPos p_225624_2_) {
        return p_225624_1_.isOnFire() ? 15 : p_225624_1_.level.getBrightness(LightType.BLOCK, p_225624_2_);
    }

    public static void renderSide(IVertexBuilder p_229119_0_, Matrix4f p_229119_1_, float p_229119_2_, float p_229119_3_, float p_229119_4_, int p_229119_5_, int p_229119_6_, int p_229119_7_, int p_229119_8_, float p_229119_9_, float p_229119_10_, float p_229119_11_, float p_229119_12_) {
        int i = 24;
        for (int j = 0; j < 24; ++j) {
            float f = (float) j / 23.0F;
            int k = (int) MathHelper.lerp(f, (float) p_229119_5_, (float) p_229119_6_);
            int l = (int) MathHelper.lerp(f, (float) p_229119_7_, (float) p_229119_8_);
            int i1 = LightTexture.pack(k, l);
            addVertexPair(p_229119_0_, p_229119_1_, i1, p_229119_2_, p_229119_3_, p_229119_4_, p_229119_9_, p_229119_10_, 24, j, false, p_229119_11_, p_229119_12_);
            addVertexPair(p_229119_0_, p_229119_1_, i1, p_229119_2_, p_229119_3_, p_229119_4_, p_229119_9_, p_229119_10_, 24, j + 1, true, p_229119_11_, p_229119_12_);
        }

    }

    public static void addVertexPair(IVertexBuilder p_229120_0_, Matrix4f p_229120_1_, int p_229120_2_, float p_229120_3_, float p_229120_4_, float p_229120_5_, float p_229120_6_, float p_229120_7_, int p_229120_8_, int p_229120_9_, boolean p_229120_10_, float p_229120_11_, float p_229120_12_) {
        float f = 0.5F;
        float f1 = 0.4F;
        float f2 = 0.3F;
        if (p_229120_9_ % 2 == 0) {
            f *= 0.7F;
            f1 *= 0.7F;
            f2 *= 0.7F;
        }

        float f3 = (float) p_229120_9_ / (float) p_229120_8_;
        float f4 = p_229120_3_ * f3;
        float f5 = p_229120_4_ > 0.0F ? p_229120_4_ * f3 * f3 : p_229120_4_ - p_229120_4_ * (1.0F - f3) * (1.0F - f3);
        float f6 = p_229120_5_ * f3;
        if (!p_229120_10_) {
            p_229120_0_.vertex(p_229120_1_, f4 + p_229120_11_, f5 + p_229120_6_ - p_229120_7_, f6 - p_229120_12_).color(f, f1, f2, 1.0F).uv2(p_229120_2_).endVertex();
        }

        p_229120_0_.vertex(p_229120_1_, f4 - p_229120_11_, f5 + p_229120_7_, f6 + p_229120_12_).color(f, f1, f2, 1.0F).uv2(p_229120_2_).endVertex();
        if (p_229120_10_) {
            p_229120_0_.vertex(p_229120_1_, f4 + p_229120_11_, f5 + p_229120_6_ - p_229120_7_, f6 - p_229120_12_).color(f, f1, f2, 1.0F).uv2(p_229120_2_).endVertex();
        }
    }
}
