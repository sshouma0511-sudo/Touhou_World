package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_CreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Touhou_World.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TOUHOU_TAB =
            TABS.register("touhou_tab",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(Touhou_World_Items.MINI_BAGUA_FURNACE.get()))
                            .title(Component.translatable("itemGroup.touhou_tab"))
                            .displayItems((params, output) -> {
                                output.accept(Touhou_World_Items.FAIRYDUST.get());
                                output.accept(Touhou_World_Items.TICKETOFGACHA.get());
                                output.accept(Touhou_World_Items.YATSUHASHI.get());
                                output.accept(Touhou_World_Items.YATSUHASHI_FAIRY.get());
                                output.accept(Touhou_World_Items.YAKITORI_FAIRY.get());
                                output.accept(Touhou_World_Items.SPAWN_MAID_FARMER_ITEM.get());
                                output.accept(Touhou_World_Items.SPAWN_MAID_DELIVERY_ITEM.get());
                                output.accept(Touhou_World_Items.SOULFRAGMENT.get());
                                output.accept(Touhou_World_Items.SOUL.get());
                                output.accept(Touhou_World_Items.Soul_Clump.get());
                                output.accept(Touhou_World_Items.SOUL_REIMU.get());
                                output.accept(Touhou_World_Items.SOUL_MARISA.get());
                                output.accept(Touhou_World_Items.SOUL_RUMIA.get());
                                output.accept(Touhou_World_Items.SOUL_CIRNO.get());
                                output.accept(Touhou_World_Items.SOUL_MEIRIN.get());
                                output.accept(Touhou_World_Items.SOUL_PATCHOULI.get());
                                output.accept(Touhou_World_Items.SOUL_SAKUYA.get());
                                output.accept(Touhou_World_Items.SOUL_REMILIA.get());
                                output.accept(Touhou_World_Items.SOUL_FlANDRE.get());
                                //output.accept(Touhou_World_Items.MINI_BAGUA_FURNACE.get());
                                output.accept(Touhou_World_Items.BADGE_FRAGMENT.get());
                                output.accept(Touhou_World_Items.REIMU_BADGE.get());
                                output.accept(Touhou_World_Items.MARISA_BADGE.get());
                                output.accept(Touhou_World_Items.RUMIA_BADGE.get());
                                output.accept(Touhou_World_Items.RUMIA_FRIENDLY_BADGE.get());
                                output.accept(Touhou_World_Items.CIRNO_BADGE.get());
                                output.accept(Touhou_World_Items.CIRNO_FRIENDLY_BADGE.get());
                                output.accept(Touhou_World_Items.MEIRIN_BADGE.get());
                                output.accept(Touhou_World_Items.MEIRIN_FRIENDLY_BADGE.get());
                                output.accept(Touhou_World_Items.PATCHOULI_BADGE.get());
                                output.accept(Touhou_World_Items.PATCHOULI_FRIENDLY_BADGE.get());
                                output.accept(Touhou_World_Items.SAKUYA_BADGE.get());
                                output.accept(Touhou_World_Items.REMILIA_BADGE.get());
                                output.accept(Touhou_World_Items.REMILIA_FRIENDLY_BADGE.get());
                                output.accept(Touhou_World_Items.FlANDRE_BADGE.get());
                                output.accept(Touhou_World_Items.FlANDRE_FRIENDLY_BADGE.get());
                                //
                                output.accept(Touhou_World_Items.DOLL.get());
                                output.accept(Touhou_World_Items.REIMU_TROPHY.get());
                                output.accept(Touhou_World_Items.MARISA_TROPHY.get());
                                output.accept(Touhou_World_Items.RUMIA_TROPHY.get());
                                output.accept(Touhou_World_Items.CIRNO_TROPHY.get());
                                output.accept(Touhou_World_Items.MEIRIN_TROPHY.get());
                                output.accept(Touhou_World_Items.PATCHOULI_TROPHY.get());
                                output.accept(Touhou_World_Items.SAKUYA_TROPHY.get());
                                output.accept(Touhou_World_Items.REMILIA_TROPHY.get());
                                output.accept(Touhou_World_Items.FlANDRE_TROPHY.get());
                                /*
                                output.accept(Touhou_World_Items.MAROON.get());
                                output.accept(Touhou_World_Items.SPEAR_THE_GUNGNIR.get());
                                output.accept(Touhou_World_Items.LEVATEIN.get());
                                */
                                output.accept(Touhou_World_Items.RUMIA_S_CLOTHES_HAT.get());
                                output.accept(Touhou_World_Items.RUMIA_S_CLOTHES_UPPER_PART.get());
                                output.accept(Touhou_World_Items.RUMIA_S_CLOTHES_BOTTOM.get());
                                output.accept(Touhou_World_Items.RUMIA_S_CLOTHES_SHOES.get());

                                output.accept(Touhou_World_Items.CIRNO_S_CLOTHES_HAT.get());
                                output.accept(Touhou_World_Items.CIRNO_S_CLOTHES_UPPER_PART.get());
                                output.accept(Touhou_World_Items.CIRNO_S_CLOTHES_BOTTOM.get());
                                output.accept(Touhou_World_Items.CIRNO_S_CLOTHES_SHOES.get());

                                output.accept(Touhou_World_Items.THE_DAMNED_STALKERS_RECORD.get());
                                output.accept(Touhou_World_Items.TOMBOYISH_GIRL_IN_LOVE_RECORD.get());
                                /*
                                output.accept(Touhou_World_Items.SPEED_MAGATAMA.get());
                                output.accept(Touhou_World_Items.HERL_MAGATAMA.get());
                                output.accept(Touhou_World_Items.RECOVERY_MAGICAL_MAGATAMA.get());
                                */
                                output.accept(Touhou_World_Items.BANKNOTE_FAIRY_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.CHUNK_LOADER_BLOCK_ITEM.get());

                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_BRICK_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_BRICK_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_BRICK_BOARD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_BRICK_SLAB_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WINDOW_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_CONCRETE_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_PILLAR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WOOD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WOOD_BOARD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_DARK_WOOD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_DARK_WOOD_BOARD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WHITE_WOOD_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WHITE_WOOD_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WHITE_WOOL_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_WHITE_WOOL_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_RED_WOOL_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_RED_WOOL_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_YELLOW_LINE_CORNER_WOOL_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.SCARLET_DEVIL_MANSION_YELLOW_LINE_THREE_WOOL_BLOCK_ITEM.get());

                                output.accept(Touhou_World_Items.SHIRAKAWA_GRAVEL_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_BLOCK2_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_BLOCK3_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_BLOCK4_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_STAIR_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_SLAB_BLOCK_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_SLAB_BLOCK2_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_SLAB_BLOCK3_ITEM.get());
                                output.accept(Touhou_World_Items.ROOF_SLAB_BLOCK4_ITEM.get());
                                output.accept(Touhou_World_Items.TATAMI_ITEM.get());

                                output.accept(Touhou_World_Items.GENSOKYO_PORTAL_FRAME_BLOCK_ITEM.get());
                            })
                            .build()
            );
}
