package com.touhou_world.touhou_world_mod.particle;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_Particles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, "touhou_world");

    public static final RegistryObject<SimpleParticleType> LASER_PARTICLE =
            PARTICLES.register("laser_particle", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> VOID_SPACE_PARTICLE =
            PARTICLES.register("void_space_particle", () -> new SimpleParticleType(true));

    public static void register(IEventBus bus) {
        PARTICLES.register(bus);
    }
}
