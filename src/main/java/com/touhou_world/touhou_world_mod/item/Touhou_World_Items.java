package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.armorItem.CirnoSClothesArmorItem;
import com.touhou_world.touhou_world_mod.armorItem.RumiaSClothesArmorItem;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.item.character.Flandre.Levatein;
import com.touhou_world.touhou_world_mod.item.character.Cirno.*;
import com.touhou_world.touhou_world_mod.item.character.Flandre.*;
import com.touhou_world.touhou_world_mod.item.character.Meirin.*;
import com.touhou_world.touhou_world_mod.item.character.Patchouli.*;
import com.touhou_world.touhou_world_mod.item.character.Remilia.*;
import com.touhou_world.touhou_world_mod.item.character.Rumia.*;
import com.touhou_world.touhou_world_mod.item.character.Sakuya.*;
import com.touhou_world.touhou_world_mod.item.character.Remilia.SpearTheGungnir;
import com.touhou_world.touhou_world_mod.item.Magatama.HealMagatama;
import com.touhou_world.touhou_world_mod.item.Magatama.RecoveryMagicalMagatama;
import com.touhou_world.touhou_world_mod.item.Magatama.SpeedMagatama;
import com.touhou_world.touhou_world_mod.material.CirnoArmorMaterials;
import com.touhou_world.touhou_world_mod.material.RumiaArmorMaterials;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class Touhou_World_Items {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "touhou_world");

    public static final RegistryObject<Item> MINI_BAGUA_FURNACE =
            ITEMS.register("mini_bagua_furnace", () -> new MiniBaguaFurnaceItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MINI_BAGUA_FURNACE_SUMMER =
            ITEMS.register("mini_bagua_furnace_summer", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MINI_BAGUA_FURNACE_HALLOWEEN =
            ITEMS.register("mini_bagua_furnace_halloween", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MINI_BAGUA_FURNACE_WINTER =
            ITEMS.register("mini_bagua_furnace_winter", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> FAIRYDUST =
            ITEMS.register("fairy_dust", () -> new Item(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> TICKETOFGACHA =
            ITEMS.register("ticket_of_gacha", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));


    //FOOD
    public static final RegistryObject<Item> YATSUHASHI =
            ITEMS.register("yatsuhashi",
                    () -> new Item(new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(6)        // 満腹度（肉1つ=2）
                                    .saturationMod(0.4F) // 隠し満腹度
                                    .build())));
    public static final RegistryObject<Item> YATSUHASHI_FAIRY =
            ITEMS.register("yatsuhashi_fairy",
                    () -> new Item(new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(12)        // 満腹度（肉1つ=2）
                                    .saturationMod(0.8F) // 隠し満腹度
                                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0F)
                                    .build())));
    public static final RegistryObject<Item> YAKITORI_FAIRY =
            ITEMS.register("yakitori_fairy",
                    () -> new Item(new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(12)        // 満腹度（肉1つ=2）
                                    .saturationMod(0.8F) // 隠し満腹度
                                    .effect(() -> new MobEffectInstance(Touhou_World_Effects.RECOVERYMAGICALPOWER.get(), 100, 0), 1.0F)
                                    .build())));
    public static final RegistryObject<Item> CANDY =
            ITEMS.register("candy",
                    () -> new Item(new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(20)        // 満腹度（肉1つ=2）
                                    .saturationMod(0.5F) // 隠し満腹度
                                    .build())));


    //ARMOR
    public static final RegistryObject<Item> RUMIA_S_CLOTHES_HAT =
            ITEMS.register("rumia_s_clothes_hat", () -> new RumiaSClothesArmorItem(RumiaArmorMaterials.RUMIA_S_CLOTHES, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> RUMIA_S_CLOTHES_UPPER_PART =
            ITEMS.register("rumia_s_clothes_upper_part", () -> new RumiaSClothesArmorItem(RumiaArmorMaterials.RUMIA_S_CLOTHES, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> RUMIA_S_CLOTHES_BOTTOM =
            ITEMS.register("rumia_s_clothes_bottom", () -> new RumiaSClothesArmorItem(RumiaArmorMaterials.RUMIA_S_CLOTHES, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> RUMIA_S_CLOTHES_SHOES =
            ITEMS.register("rumia_s_clothes_shoes", () -> new RumiaSClothesArmorItem(RumiaArmorMaterials.RUMIA_S_CLOTHES, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> CIRNO_S_CLOTHES_HAT =
            ITEMS.register("cirno_s_clothes_hat", () -> new CirnoSClothesArmorItem(CirnoArmorMaterials.CIRNO_S_CLOTHES, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> CIRNO_S_CLOTHES_UPPER_PART =
            ITEMS.register("cirno_s_clothes_upper_part", () -> new CirnoSClothesArmorItem(CirnoArmorMaterials.CIRNO_S_CLOTHES, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> CIRNO_S_CLOTHES_BOTTOM =
            ITEMS.register("cirno_s_clothes_bottom", () -> new CirnoSClothesArmorItem(CirnoArmorMaterials.CIRNO_S_CLOTHES, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> CIRNO_S_CLOTHES_SHOES =
            ITEMS.register("cirno_s_clothes_shoes", () -> new CirnoSClothesArmorItem(CirnoArmorMaterials.CIRNO_S_CLOTHES, ArmorItem.Type.BOOTS, new Item.Properties()));

    //Magatama
    public static final RegistryObject<Item> SPEED_MAGATAMA =
            ITEMS.register("speed_magatama", () -> new SpeedMagatama(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> HERL_MAGATAMA =
            ITEMS.register("heal_magatama", () -> new HealMagatama(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> RECOVERY_MAGICAL_MAGATAMA =
            ITEMS.register("recovery_magical_magatama", () -> new RecoveryMagicalMagatama(new Item.Properties().stacksTo(1)));

    //Recoed
    public static final RegistryObject<Item> THE_DAMNED_STALKERS_RECORD = ITEMS.register("record_the_embodiment_of_scarlet_devil_the_damned_stalkers",
            () -> new RecordItem(
                    15, // コンパレーターの出力強度 (0-15)
                    Touhou_World_Sounds.THE_DAMNED_STALKERS, // サウンドイベント
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), // プロパティ
                    3700 // 185秒 * 20
            ));
    public static final RegistryObject<Item> TOMBOYISH_GIRL_IN_LOVE_RECORD = ITEMS.register("record_the_embodiment_of_scarlet_devil_tomboyish_girl_in_love",
            () -> new RecordItem(
                    15, // コンパレーターの出力強度 (0-15)
                    Touhou_World_Sounds.TOMBOYISH_GIRL_IN_LOVE, // サウンドイベント
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), // プロパティ
                    3700 // 185秒 * 20
            ));

    //Maid
    public static final RegistryObject<Item> SPAWN_MAID_FARMER_ITEM =
            ITEMS.register("spawn_maid_farmer_item", () -> new SpawnMaidFarmerItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> SPAWN_MAID_DELIVERY_ITEM =
            ITEMS.register("spawn_maid_delivery_item", () -> new SpawnMaidDeliveryItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    //Soul
    public static final RegistryObject<Item> SOULFRAGMENT =
            ITEMS.register("soul_fragment", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> SOUL =
            ITEMS.register("soul", () -> new Soul(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> Soul_Clump =
            ITEMS.register("soul_clump", () -> new SoulClump(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> SOUL_REIMU =
            ITEMS.register("soul_reimu", () -> new SoulReimu(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_MARISA =
            ITEMS.register("soul_marisa", () -> new SoulMarisa(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_RUMIA =
            ITEMS.register("soul_rumia", () -> new SoulRumia(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_CIRNO =
            ITEMS.register("soul_cirno", () -> new SoulCirno(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_MEIRIN =
            ITEMS.register("soul_meirin", () -> new SoulMeirin(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_PATCHOULI =
            ITEMS.register("soul_patchouli", () -> new SoulPatchouli(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_SAKUYA =
            ITEMS.register("soul_sakuya", () -> new SoulSakuya(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_REMILIA =
            ITEMS.register("soul_remilia", () -> new SoulRemilia(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SOUL_FlANDRE =
            ITEMS.register("soul_flandre", () -> new SoulFlandre(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    //Badge
    public static final RegistryObject<Item> BADGE_FRAGMENT =
            ITEMS.register("badge_fragment", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> BADGE_FRAGMENT_SUMMER =
            ITEMS.register("badge_fragment_summer", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> BADGE_FRAGMENT_HALLOWEEN =
            ITEMS.register("badge_fragment_halloween", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> BADGE_FRAGMENT_WINTER =
            ITEMS.register("badge_fragment_winter", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> REIMU_BADGE =
            ITEMS.register("reimu_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> MARISA_BADGE =
            ITEMS.register("marisa_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    /// RUMIA
    public static final RegistryObject<Item> RUMIA_BADGE =
            ITEMS.register("rumia_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> RUMIA_BADGE_HALLOWEEN =
            ITEMS.register("rumia_badge_halloween", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> RUMIA_BADGE_WINTER =
            ITEMS.register("rumia_badge_winter", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> RUMIA_FRIENDLY_BADGE =
            ITEMS.register("rumia_friendly_badge", () -> new RumiaFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// CIRNO
    public static final RegistryObject<Item> CIRNO_BADGE =
            ITEMS.register("cirno_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> CIRNO_BADGE_HALLOWEEN =
            ITEMS.register("cirno_badge_halloween", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> CIRNO_BADGE_WINTER =
            ITEMS.register("cirno_badge_winter", () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> CIRNO_FRIENDLY_BADGE =
            ITEMS.register("cirno_friendly_badge", () -> new CirnoFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// MEIRIN
    public static final RegistryObject<Item> MEIRIN_BADGE =
            ITEMS.register("meirin_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> MEIRIN_FRIENDLY_BADGE =
            ITEMS.register("meirin_friendly_badge", () -> new MeirinFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// PATCHOULI
    public static final RegistryObject<Item> PATCHOULI_BADGE =
            ITEMS.register("patchouli_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> PATCHOULI_FRIENDLY_BADGE =
            ITEMS.register("patchouli_friendly_badge", () -> new PatchouliFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// SAKUYA
    public static final RegistryObject<Item> SAKUYA_BADGE =
            ITEMS.register("sakuya_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    /// REMILIA
    public static final RegistryObject<Item> REMILIA_BADGE =
            ITEMS.register("remilia_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> REMILIA_FRIENDLY_BADGE =
            ITEMS.register("remilia_friendly_badge", () -> new RemiliaFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// FlANDRE
    public static final RegistryObject<Item> FlANDRE_BADGE =
            ITEMS.register("flandre_badge", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> FlANDRE_FRIENDLY_BADGE =
            ITEMS.register("flandre_friendly_badge", () -> new FlandreFriendlyBadge(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    //Trophy
    public static final RegistryObject<Item> DOLL =
            ITEMS.register("doll", () -> new Item(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> REIMU_TROPHY =
            ITEMS.register("reimu_trophy", () -> new ReimuTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> MARISA_TROPHY =
            ITEMS.register("marisa_trophy", () -> new MarisaTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// RUMIA
    public static final RegistryObject<Item> RUMIA_TROPHY =
            ITEMS.register("rumia_trophy", () -> new RumiaTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> RUMIA_TROPHY_SUMMER =
            ITEMS.register("rumia_trophy_summer", () -> new RumiaTrophySummer(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> RUMIA_TROPHY_HALLOWEEN =
            ITEMS.register("rumia_trophy_halloween", () -> new RumiaTrophyHalloween(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> RUMIA_TROPHY_WINTER =
            ITEMS.register("rumia_trophy_winter", () -> new RumiaTrophyWinter(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /// CIRNO
    public static final RegistryObject<Item> CIRNO_TROPHY =
            ITEMS.register("cirno_trophy", () -> new CirnoTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> CIRNO_TROPHY_SUMMER =
            ITEMS.register("cirno_trophy_summer", () -> new CirnoTrophySummer(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> CIRNO_TROPHY_HALLOWEEN =
            ITEMS.register("cirno_trophy_halloween", () -> new CirnoTrophyHalloween(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> CIRNO_TROPHY_WINTER =
            ITEMS.register("cirno_trophy_winter", () -> new CirnoTrophyWinter(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> MEIRIN_TROPHY =
            ITEMS.register("meirin_trophy", () -> new MeirinTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> PATCHOULI_TROPHY =
            ITEMS.register("patchouli_trophy", () -> new PatchouliTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> SAKUYA_TROPHY =
            ITEMS.register("sakuya_trophy", () -> new SakuyaTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> REMILIA_TROPHY =
            ITEMS.register("remilia_trophy", () -> new RemiliaTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> FlANDRE_TROPHY =
            ITEMS.register("flandre_trophy", () -> new FlandreTrophy(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));


    public static final RegistryObject<Item> MAROON =
            ITEMS.register("maroon", () -> new Maroon(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> SPEAR_THE_GUNGNIR =
            ITEMS.register("spear_the_gungnir", () -> new SpearTheGungnir(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> LEVATEIN =
            ITEMS.register("levatein", () -> new Levatein(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> KNIFE =
            ITEMS.register("knife", () -> new Knife(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));


    // BLOCK
    public static final RegistryObject<Item> BANKNOTE_FAIRY_BLOCK_ITEM =
            ITEMS.register("banknote_fairy_block", () -> new BlockItem(Touhou_World_Blocks.BANKNOTE_FAIRY_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> CHUNK_LOADER_BLOCK_ITEM =
            ITEMS.register("chunk_loader_block", () -> new BlockItem(Touhou_World_Blocks.CHUNK_LOADER.get(), new Item.Properties()));

    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_BRICK_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_brick_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_BRICK_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_BRICK_STAIR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_brick_stair_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_BRICK_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_BRICK_BOARD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_brick_board_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_BRICK_BOARD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_BRICK_SLAB_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_brick_slab_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_BRICK_SLAB_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WINDOW_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_window_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WINDOW_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_CONCRETE_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_concrete_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_CONCRETE_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_purple_concrete_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_PILLAR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_purple_concrete_pillar_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_PILLAR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WOOD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_wood_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WOOD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WOOD_BOARD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_wood_board_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WOOD_BOARD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_DARK_WOOD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_dark_wood_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_DARK_WOOD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_DARK_WOOD_BOARD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_dark_wood_board_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_DARK_WOOD_BOARD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WHITE_WOOD_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_white_wood_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WHITE_WOOD_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WHITE_WOOD_STAIR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_white_wood_stair_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WHITE_WOOD_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WHITE_WOOL_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_white_wool_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WHITE_WOOL_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_WHITE_WOOL_STAIR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_white_wool_stair_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WHITE_WOOL_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_RED_WOOL_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_red_wool_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_RED_WOOL_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_RED_WOOL_STAIR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_red_wool_stair_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_RED_WOOL_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_yellow_line_wool_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_STAIR_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_yellow_line_wool_stair_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_YELLOW_LINE_CORNER_WOOL_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_yellow_line_corner_wool_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_YELLOW_LINE_CORNER_WOOL_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SCARLET_DEVIL_MANSION_YELLOW_LINE_THREE_WOOL_BLOCK_ITEM =
            ITEMS.register("scarlet_devil_mansion_yellow_line_three_wool_block", () -> new BlockItem(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_YELLOW_LINE_THREE_WOOL_BLOCK.get(), new Item.Properties()));

    public static final RegistryObject<Item> SHIRAKAWA_GRAVEL_ITEM =
            ITEMS.register("shirakawa_gravel", () -> new BlockItem(Touhou_World_Blocks.SHIRAKAWA_GRAVEL.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_BLOCK_ITEM =
            ITEMS.register("roof_block", () -> new BlockItem(Touhou_World_Blocks.ROOF_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_BLOCK2_ITEM =
            ITEMS.register("roof_block2", () -> new BlockItem(Touhou_World_Blocks.ROOF_BLOCK2.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_BLOCK3_ITEM =
            ITEMS.register("roof_block3", () -> new BlockItem(Touhou_World_Blocks.ROOF_BLOCK3.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_BLOCK4_ITEM =
            ITEMS.register("roof_block4", () -> new BlockItem(Touhou_World_Blocks.ROOF_BLOCK4.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_SLAB_BLOCK_ITEM =
            ITEMS.register("roof_slab_block", () -> new BlockItem(Touhou_World_Blocks.ROOF_SLAB_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_SLAB_BLOCK2_ITEM =
            ITEMS.register("roof_slab_block2", () -> new BlockItem(Touhou_World_Blocks.ROOF_SLAB_BLOCK2.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_SLAB_BLOCK3_ITEM =
            ITEMS.register("roof_slab_block3", () -> new BlockItem(Touhou_World_Blocks.ROOF_SLAB_BLOCK3.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_SLAB_BLOCK4_ITEM =
            ITEMS.register("roof_slab_block4", () -> new BlockItem(Touhou_World_Blocks.ROOF_SLAB_BLOCK4.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOF_STAIR_BLOCK_ITEM =
            ITEMS.register("roof_stair_block", () -> new BlockItem(Touhou_World_Blocks.ROOF_STAIR_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> TATAMI_ITEM =
            ITEMS.register("tatami", () -> new BlockItem(Touhou_World_Blocks.TATAMI.get(), new Item.Properties()));

    public static final RegistryObject<Item> GENSOKYO_PORTAL_FRAME_BLOCK_ITEM =
            ITEMS.register("gensokyo_portal_frame_block", () -> new BlockItem(Touhou_World_Blocks.GENSOKYO_PORTAL_FRAME_BLOCK.get(), new Item.Properties()));


    public static void register(IEventBus bus) {
            ITEMS.register(bus);
    }

    public static ItemStack SoulExe(String soul) {
        return switch (soul) {
            case "Null" -> new ItemStack(Touhou_World_Items.SOUL.get());
            case "Reimu" -> new ItemStack(Touhou_World_Items.SOUL_REIMU.get());
            case "Marisa" -> new ItemStack(Touhou_World_Items.SOUL_MARISA.get());
            case "Rumia" -> new ItemStack(Touhou_World_Items.SOUL_RUMIA.get());
            case "Cirno" -> new ItemStack(Touhou_World_Items.SOUL_CIRNO.get());
            case "Meirin" -> new ItemStack(Touhou_World_Items.SOUL_MEIRIN.get());
            case "Patchouli" -> new ItemStack(Touhou_World_Items.SOUL_PATCHOULI.get());
            case "Sakuya" -> new ItemStack(Touhou_World_Items.SOUL_SAKUYA.get());
            case "Remilia" -> new ItemStack(Touhou_World_Items.SOUL_REMILIA.get());
            case "Flandre" -> new ItemStack(Touhou_World_Items.SOUL_FlANDRE.get());
            default -> ItemStack.EMPTY; // 不正値対策
        };
    }
}
