package com.touhou_world.touhou_world_mod.sound;

import com.touhou_world.touhou_world_mod.Touhou_World;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_Sounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "touhou_world");

    public static final RegistryObject<SoundEvent> SHOTBULLET =
            SOUNDS.register("shot_bullet",
                    () -> SoundEvent.createVariableRangeEvent(
                            new ResourceLocation("touhou_world", "shot_bullet")));

    public static final RegistryObject<SoundEvent> HIT_PEERLESS_SEAL_BULLET =
            SOUNDS.register("peerless_seal_bullet_hit",
                    () -> SoundEvent.createVariableRangeEvent(
                            new ResourceLocation("touhou_world", "peerless_seal_bullet_hit")));

    //Record
    public static final RegistryObject<SoundEvent> THE_DAMNED_STALKERS =
            SOUNDS.register("record.the_embodiment_of_scarlet_devil.the_damned_stalkers",
                    () -> SoundEvent.createVariableRangeEvent(
                            new ResourceLocation("touhou_world", "record.the_embodiment_of_scarlet_devil.the_damned_stalkers")));

    public static final RegistryObject<SoundEvent> TOMBOYISH_GIRL_IN_LOVE =
            SOUNDS.register("record.the_embodiment_of_scarlet_devil.tomboyish_girl_in_love",
                    () -> SoundEvent.createVariableRangeEvent(
                            new ResourceLocation("touhou_world", "record.the_embodiment_of_scarlet_devil.tomboyish_girl_in_love")));



    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}
