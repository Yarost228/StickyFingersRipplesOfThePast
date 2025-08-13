package com.hk47bot.rotp_stfn.client;

import com.github.standobyte.jojo.client.particle.BloodParticle;
import com.github.standobyte.jojo.init.ModParticles;
import com.hk47bot.rotp_stfn.RotpStickyFingersAddon;
import com.hk47bot.rotp_stfn.client.render.particle.ZipperParticle;
import com.hk47bot.rotp_stfn.client.render.renderer.bodypart.HumanoidArmRenderer;
import com.hk47bot.rotp_stfn.client.render.renderer.bodypart.HumanoidHeadRenderer;
import com.hk47bot.rotp_stfn.client.render.renderer.bodypart.HumanoidLegRenderer;
import com.hk47bot.rotp_stfn.client.render.renderer.tileentity.StickyFingersZipperBlockRenderer;
import com.hk47bot.rotp_stfn.client.render.renderer.projectile.ExtendedPunchRenderer;

import com.hk47bot.rotp_stfn.client.render.renderer.stand.StickyFingersUpdatedRenderer;
import com.hk47bot.rotp_stfn.client.ui.ZipperInventoryMenu;
import com.hk47bot.rotp_stfn.client.ui.EntityZipperInventoryMenu;
import com.hk47bot.rotp_stfn.init.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ParticleFactoryRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = RotpStickyFingersAddon.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientInit {
    
    @SubscribeEvent
    public static void onFMLClientSetup(FMLClientSetupEvent event) {
        Minecraft mc = event.getMinecraftSupplier().get();
        RenderingRegistry.registerEntityRenderingHandler(
                InitStands.STAND_STICKY_FINGERS.getEntityType(), StickyFingersUpdatedRenderer::new);
        ScreenManager.register(InitContainers.STICKY_FINGERS_ENTITY_CONTAINER.get(), EntityZipperInventoryMenu::new);
        ScreenManager.register(InitContainers.STICKY_FINGERS_BLOCK_CONTAINER.get(), ZipperInventoryMenu::new);

        RenderingRegistry.registerEntityRenderingHandler(InitEntities.EXTENDED_PUNCH.get(), ExtendedPunchRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(InitEntities.PLAYER_HEAD.get(), HumanoidHeadRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(InitEntities.PLAYER_ARM.get(), HumanoidArmRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(InitEntities.PLAYER_LEG.get(), HumanoidLegRenderer::new);
        ClientRegistry.bindTileEntityRenderer(InitTileEntities.ZIPPER_TILE_ENTITY.get(), StickyFingersZipperBlockRenderer::new);
        RenderTypeLookup.setRenderLayer(InitBlocks.STICKY_FINGERS_ZIPPER.get(), RenderType.cutoutMipped());
        ClientEvents.init(mc);
    }
    @SubscribeEvent
    public static void onMcConstructor(ParticleFactoryRegisterEvent event) {
        Minecraft mc = Minecraft.getInstance();
        mc.particleEngine.register(InitParticles.FLOOR_ZIPPER.get(), ZipperParticle.Factory::new);
    }
}
