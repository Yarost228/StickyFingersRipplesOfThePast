package com.hk47bot.rotp_stfn.client.render.particle;

import com.github.standobyte.jojo.client.particle.AirStreamParticle;
import com.github.standobyte.jojo.util.general.MathUtil;
import com.hk47bot.rotp_stfn.client.render.renderer.tileentity.StickyFingersZipperBlockRenderer;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particles.BasicParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Matrix4f;
import net.minecraft.util.math.vector.Quaternion;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.vector.Vector3f;

public class ZipperParticle extends SpriteTexturedParticle {
    protected ZipperParticle(ClientWorld world, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(world, x, y, z, xSpeed, ySpeed, zSpeed);
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        quadSize *= 2;
    }
    @Override
    public IParticleRenderType getRenderType() {
        return IParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }
    @Override
    public void render(IVertexBuilder vertexBuilder, ActiveRenderInfo renderInfo, float partialTick) {
        renderFromRotation(vertexBuilder, renderInfo, partialTick, true);
        renderFromRotation(vertexBuilder, renderInfo, partialTick, false);
    }

    private void renderFromRotation(IVertexBuilder vertexBuilder, ActiveRenderInfo renderInfo, float partialTick, boolean mirror) {
        Vector3d pos = renderInfo.getPosition();
        float f = (float) (MathHelper.lerp(partialTick, xo, x) - pos.x());
        float f1 = (float) (MathHelper.lerp(partialTick, yo, y) - pos.y());
        float f2 = (float) (MathHelper.lerp(partialTick, zo, z) - pos.z());
        Quaternion quaternion = new Quaternion(0.0F, 0.0F, 0.0F, 1.0F);
        quaternion.mul(Vector3f.ZP.rotation(90 * MathUtil.DEG_TO_RAD));
        if (mirror) {
            quaternion.mul(Vector3f.YP.rotation((float) Math.PI / 2F));
        }
        else {
            quaternion.mul(Vector3f.YP.rotation(-(float) Math.PI / 2F));
        }


        Vector3f vector3f1 = new Vector3f(-1.0F, -1.0F, 0.0F);
        vector3f1.transform(quaternion);
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.transform(quaternion);
            vector3f.add(f, f1, f2);
        }

        float u0 = mirror ? getU1() : getU0();
        float u1 = mirror ? getU0() : getU1();
        float v0 = getV0();
        float v1 = getV1();
        int light = getLightColor(partialTick);
        vertexBuilder.vertex(avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(u1, v1).color(rCol, gCol, bCol, alpha).uv2(light).endVertex();
        vertexBuilder.vertex(avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(u1, v0).color(rCol, gCol, bCol, alpha).uv2(light).endVertex();
        vertexBuilder.vertex(avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(u0, v0).color(rCol, gCol, bCol, alpha).uv2(light).endVertex();
        vertexBuilder.vertex(avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(u0, v1).color(rCol, gCol, bCol, alpha).uv2(light).endVertex();
        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.transform(quaternion);
            vector3f.add(f, f1, f2);
        }
        Minecraft mc = Minecraft.getInstance();
        RenderType enderSkyRenderType = StickyFingersZipperBlockRenderer.StickyFingersZipperRenderType.endPortalNoFog(0);
        IVertexBuilder skyBuffer = mc.renderBuffers().bufferSource().getBuffer(enderSkyRenderType);

        Vector3f[] avector3f2 = new Vector3f[]{new Vector3f(-1.0F, -1.0F, -0.01F), new Vector3f(-1.0F, 1.0F, -0.01F), new Vector3f(1.0F, 1.0F, -0.01F), new Vector3f(1.0F, -1.0F, -0.01F)};

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f2[i];
            vector3f.transform(quaternion);
            vector3f.add(f, f1, f2);
        }

        skyBuffer.vertex(avector3f2[0].x(), avector3f2[0].y(), avector3f2[0].z()).color(rCol, gCol, bCol, alpha).uv(4.0F, 4.0F).endVertex();
        skyBuffer.vertex(avector3f2[1].x(), avector3f2[1].y(), avector3f2[1].z()).color(rCol, gCol, bCol, alpha).uv(0.0F, 4.0F).endVertex();
        skyBuffer.vertex(avector3f2[2].x(), avector3f2[2].y(), avector3f2[2].z()).color(rCol, gCol, bCol, alpha).uv(0.0F, 0.0F).endVertex();
        skyBuffer.vertex(avector3f2[3].x(), avector3f2[3].y(), avector3f2[3].z()).color(rCol, gCol, bCol, alpha).uv(4.0F, 0.0F).endVertex();
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (age++ >= lifetime) {
            remove();
        } else {
            move(xd, yd, zd);
        }
    }


    public static class Factory implements IParticleFactory<BasicParticleType> {
        private final IAnimatedSprite spriteSet;

        public Factory(IAnimatedSprite sprite) {
            this.spriteSet = sprite;
        }

        @Override
        public Particle createParticle(BasicParticleType type, ClientWorld world, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            ZipperParticle particle = new ZipperParticle(world, x, y, z, xSpeed, ySpeed, zSpeed);
            particle.pickSprite(spriteSet);
            particle.scale(1F);
            particle.setLifetime(20);
            particle.hasPhysics = false;
            return particle;
        }
    }
}
