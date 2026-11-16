package com.touhou_world.touhou_world_mod.particle;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientParticleRegistry {
    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        System.out.println("[Client] Registering laser particle");
        event.registerSpriteSet(Touhou_World_Particles.LASER_PARTICLE.get(), LaserParticle.Provider::new);
        event.registerSpriteSet(Touhou_World_Particles.VOID_SPACE_PARTICLE.get(), VoidSpaceParticle.Provider::new);
    }
}