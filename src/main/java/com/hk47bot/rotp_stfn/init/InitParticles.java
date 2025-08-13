package com.hk47bot.rotp_stfn.init;

import com.github.standobyte.jojo.JojoMod;
import com.hk47bot.rotp_stfn.RotpStickyFingersAddon;
import net.minecraft.particles.BasicParticleType;
import net.minecraft.particles.ParticleType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class InitParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, RotpStickyFingersAddon.MOD_ID);

    public static final RegistryObject<BasicParticleType> FLOOR_ZIPPER = PARTICLES.register("floor_zipper", () -> new BasicParticleType(false));
}
