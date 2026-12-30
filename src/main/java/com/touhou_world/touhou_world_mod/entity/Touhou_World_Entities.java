package com.touhou_world.touhou_world_mod.entity;

import com.touhou_world.touhou_world_mod.SeasonManager;
import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.boss.*;
import com.touhou_world.touhou_world_mod.entity.bullet.*;
import com.touhou_world.touhou_world_mod.entity.fairy.*;
import com.touhou_world.touhou_world_mod.entity.friendly.*;
import com.touhou_world.touhou_world_mod.entity.maid.MaidBattle;
import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class Touhou_World_Entities {
    private static int bulletTimeMax = 100;

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "touhou_world");

    public static final RegistryObject<EntityType<PPointEntity>> P_POINT =
            ENTITIES.register("p_point", () -> EntityType.Builder.<PPointEntity>of(PPointEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(15).build("p_point"));
    public static final RegistryObject<EntityType<VengefulSpirit>> VENGEFULSPIRIT =
            ENTITIES.register("vengeful_spirit", () -> EntityType.Builder.<VengefulSpirit>of(VengefulSpirit::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(8).build("vengeful_spirit"));

    public static final RegistryObject<EntityType<GrainBullet>> GRAIN_BULLET =
            ENTITIES.register("grain_bullet", () -> EntityType.Builder.<GrainBullet>of(GrainBullet::new, MobCategory.MISC).sized(0.25F, 0.25F).build("grain_bullet"));
    public static final RegistryObject<EntityType<SmallBullet>> SMALL_BULLET =
            ENTITIES.register("small_bullet", () -> EntityType.Builder.<SmallBullet>of(SmallBullet::new, MobCategory.MISC).sized(0.5F, 0.5F).build("small_bullet"));
    public static final RegistryObject<EntityType<NormalBullet>> NORMAL_BULLET =
            ENTITIES.register("normal_bullet", () -> EntityType.Builder.<NormalBullet>of(NormalBullet::new, MobCategory.MISC).sized(1.0F, 1.0F).build("normal_bullet"));
    public static final RegistryObject<EntityType<BigBullet>> BIG_BULLET =
            ENTITIES.register("big_bullet", () -> EntityType.Builder.<BigBullet>of(BigBullet::new, MobCategory.MISC).sized(2.0F, 2.0F).build("big_bullet"));
    public static final RegistryObject<EntityType<AuraBullet>> AURA_BULLET =
            ENTITIES.register("aura_bullet", () -> EntityType.Builder.<AuraBullet>of(AuraBullet::new, MobCategory.MISC).sized(0.5F, 0.5F).build("aura_bullet"));
    public static final RegistryObject<EntityType<RiceBullet>> RICE_BULLET =
            ENTITIES.register("rice_bullet", () -> EntityType.Builder.<RiceBullet>of(RiceBullet::new, MobCategory.MISC).sized(0.5F, 0.5F).build("rice_bullet"));
    public static final RegistryObject<EntityType<CrystalBullet>> CRYSTAL_BULLET =
            ENTITIES.register("crystal_bullet", () -> EntityType.Builder.<CrystalBullet>of(CrystalBullet::new, MobCategory.MISC).sized(0.5F, 0.5F).build("crystal_bullet"));
    public static final RegistryObject<EntityType<KnifeBullet>> KNIFE_BULLET =
            ENTITIES.register("knife_bullet", () -> EntityType.Builder.<KnifeBullet>of(KnifeBullet::new, MobCategory.MISC).sized(1F, 1F).build("knife_bullet"));
    public static final RegistryObject<EntityType<KunaiBullet>> KUNAI_BULLET =
            ENTITIES.register("kunai_bullet", () -> EntityType.Builder.<KunaiBullet>of(KunaiBullet::new, MobCategory.MISC).sized(1F, 1F).build("kunai_bullet"));
    public static final RegistryObject<EntityType<PeerlessSealBullet>> PEERLESS_SEAL_BULLET =
            ENTITIES.register("peerless_seal_bullet", () -> EntityType.Builder.<PeerlessSealBullet>of(PeerlessSealBullet::new, MobCategory.MISC).sized(4.0F, 4.0F).build("peerless_seal_bullet"));
    public static final RegistryObject<EntityType<FlameBullet>> FLAME_BULLET =
            ENTITIES.register("flame_bullet", () -> EntityType.Builder.<FlameBullet>of(FlameBullet::new, MobCategory.MISC).sized(1.0F, 1.0F).build("flame_bullet"));

    public static final RegistryObject<EntityType<NormalLaser>> NORMAL_LASER =
            ENTITIES.register("normal_laser", () -> EntityType.Builder.<NormalLaser>of(NormalLaser::new, MobCategory.MISC).sized(0.25F, 0.25F).build("normal_laser"));
    public static final RegistryObject<EntityType<SpecialLaser>> SPECIAL_LASER =
            ENTITIES.register("special_laser", () -> EntityType.Builder.<SpecialLaser>of(SpecialLaser::new, MobCategory.MISC).sized(0.25F, 0.25F).build("special_laser"));

    public static final RegistryObject<EntityType<DarkAura>> DARK_AURA =
            ENTITIES.register("dark_aura", () -> EntityType.Builder.<DarkAura>of(DarkAura::new, MobCategory.MISC).sized(2.0F, 2.0F).build("dark_aura"));
    public static final RegistryObject<EntityType<Freeze>> FREEZE =
            ENTITIES.register("freeze", () -> EntityType.Builder.<Freeze>of(Freeze::new, MobCategory.MISC).sized(2.0F, 2.0F).build("freeze"));

    //MOB
    public static final RegistryObject<EntityType<FairyBlue>> FAIRY_BLUE =
            ENTITIES.register("fairy_blue", () -> EntityType.Builder.<FairyBlue>of(FairyBlue::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(8).build("fairy_blue"));
    public static final RegistryObject<EntityType<FairyGreen>> FAIRY_GREEN =
            ENTITIES.register("fairy_green", () -> EntityType.Builder.<FairyGreen>of(FairyGreen::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(8).build("fairy_green"));
    public static final RegistryObject<EntityType<FairyPurple>> FAIRY_PURPLE =
            ENTITIES.register("fairy_purple", () -> EntityType.Builder.<FairyPurple>of(FairyPurple::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(8).build("fairy_purple"));
    public static final RegistryObject<EntityType<FairyRed>> FAIRY_RED =
            ENTITIES.register("fairy_red", () -> EntityType.Builder.<FairyRed>of(FairyRed::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(8).build("fairy_red"));
    public static final RegistryObject<EntityType<FairyYellow>> FAIRY_YELLOW =
            ENTITIES.register("fairy_yellow", () -> EntityType.Builder.<FairyYellow>of(FairyYellow::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(8).build("fairy_yellow"));

    public static final RegistryObject<EntityType<MaidFarmer>> MAID_FARMER =
            ENTITIES.register("maid_farmer", () -> EntityType.Builder.<MaidFarmer>of(MaidFarmer::new, MobCategory.MISC).sized(0.5F, 1.4F).clientTrackingRange(8).build("maid_farmer"));
    public static final RegistryObject<EntityType<MaidDelivery>> MAID_DELIVERY =
            ENTITIES.register("maid_delivery", () -> EntityType.Builder.<MaidDelivery>of(MaidDelivery::new, MobCategory.MISC).sized(0.5F, 1.4F).clientTrackingRange(8).build("maid_delivery"));
    public static final RegistryObject<EntityType<MaidBattle>> MAID_BATTLE =
            ENTITIES.register("maid_battle", () -> EntityType.Builder.<MaidBattle>of(MaidBattle::new, MobCategory.MONSTER).sized(0.6F, 1.8F).clientTrackingRange(8).build("maid_battle"));


    public static final RegistryObject<EntityType<Reimu>> REIMU =
            ENTITIES.register("reimu", () -> EntityType.Builder.<Reimu>of(Reimu::new, MobCategory.MISC).sized(0.8F, 1.8F).clientTrackingRange(32).build("reimu"));
    public static final RegistryObject<EntityType<Marisa>> MARISA =
            ENTITIES.register("marisa", () -> EntityType.Builder.<Marisa>of(Marisa::new, MobCategory.MISC).sized(0.8F, 1.8F).clientTrackingRange(32).build("marisa"));

    public static final RegistryObject<EntityType<Rumia>> RUMIA =
            ENTITIES.register("rumia", () -> EntityType.Builder.<Rumia>of(Rumia::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(32).build("rumia"));
    public static final RegistryObject<EntityType<RumiaFriendly>> RUMIA_FRIENDLY =
            ENTITIES.register("rumia_friendly", () -> EntityType.Builder.<RumiaFriendly>of(RumiaFriendly::new, MobCategory.MISC).sized(0.5F, 1.4F).clientTrackingRange(32).build("rumia_friendly"));

    public static final RegistryObject<EntityType<Cirno>> CIRNO =
            ENTITIES.register("cirno", () -> EntityType.Builder.<Cirno>of(Cirno::new, MobCategory.MONSTER).sized(0.5F, 1.4F).clientTrackingRange(32).build("cirno"));
    public static final RegistryObject<EntityType<CirnoFriendly>> CIRNO_FRIENDLY =
            ENTITIES.register("cirno_friendly", () -> EntityType.Builder.<CirnoFriendly>of(CirnoFriendly::new, MobCategory.MISC).sized(0.5F, 1.4F).clientTrackingRange(32).build("cirno_friendly"));

    public static final RegistryObject<EntityType<Meirin>> MEIRIN =
            ENTITIES.register("meirin", () -> EntityType.Builder.<Meirin>of(Meirin::new, MobCategory.MONSTER).sized(0.8F, 2.3F).clientTrackingRange(32).build("meirin"));
    public static final RegistryObject<EntityType<MeirinFriendly>> MEIRIN_FRIENDLY =
            ENTITIES.register("meirin_friendly", () -> EntityType.Builder.<MeirinFriendly>of(MeirinFriendly::new, MobCategory.MISC).sized(0.8F, 2.3F).clientTrackingRange(32).build("meirin_friendly"));

    public static final RegistryObject<EntityType<Patchouli>> PATCHOULI =
            ENTITIES.register("patchouli", () -> EntityType.Builder.<Patchouli>of(Patchouli::new, MobCategory.MONSTER).sized(0.8F, 2.1F).clientTrackingRange(32).build("patchouli"));
    public static final RegistryObject<EntityType<PatchouliFriendly>> PATCHOULI_FRIENDLY =
            ENTITIES.register("patchouli_friendly", () -> EntityType.Builder.<PatchouliFriendly>of(PatchouliFriendly::new, MobCategory.MISC).sized(0.8F, 2.1F).clientTrackingRange(32).build("patchouli_friendly"));

    public static final RegistryObject<EntityType<Sakuya>> SAKUYA =
            ENTITIES.register("sakuya", () -> EntityType.Builder.<Sakuya>of(Sakuya::new, MobCategory.MONSTER).sized(0.8F, 2.2F).clientTrackingRange(32).build("sakuya"));

    public static final RegistryObject<EntityType<Remilia>> REMILIA =
            ENTITIES.register("remilia", () -> EntityType.Builder.<Remilia>of(Remilia::new, MobCategory.MONSTER).sized(0.7F, 1.6F).clientTrackingRange(32).build("remilia"));
    public static final RegistryObject<EntityType<RemiliaFriendly>> REMILIA_FRIENDLY =
            ENTITIES.register("remilia_friendly", () -> EntityType.Builder.<RemiliaFriendly>of(RemiliaFriendly::new, MobCategory.MISC).sized(0.7F, 1.6F).clientTrackingRange(32).build("remilia_friendly"));

    public static final RegistryObject<EntityType<Flandre>> FLANDRE =
            ENTITIES.register("flandre", () -> EntityType.Builder.<Flandre>of(Flandre::new, MobCategory.MONSTER).sized(0.7F, 1.6F).clientTrackingRange(32).build("flandre"));
    public static final RegistryObject<EntityType<FlandreClone>> FLANDRE_CLONE =
            ENTITIES.register("flandre_clone", () -> EntityType.Builder.<FlandreClone>of(FlandreClone::new, MobCategory.MONSTER).sized(0.7F, 1.6F).clientTrackingRange(32).build("flandre_clone"));
    public static final RegistryObject<EntityType<FlandreFriendly>> FLANDRE_FRIENDLY =
            ENTITIES.register("flandre_friendly", () -> EntityType.Builder.<FlandreFriendly>of(FlandreFriendly::new, MobCategory.MISC).sized(0.7F, 1.6F).clientTrackingRange(32).build("flandre_friendly"));
    public static final RegistryObject<EntityType<FlandreFriendlyClone>> FLANDRE_FRIENDLY_CLONE =
            ENTITIES.register("flandre_friendly_clone", () -> EntityType.Builder.<FlandreFriendlyClone>of(FlandreFriendlyClone::new, MobCategory.MISC).sized(0.7F, 1.6F).clientTrackingRange(32).build("flandre_friendly_clone"));


    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }

    public static int bulletTimeMax() {
        return bulletTimeMax;
    }

    public static boolean isTouhouEntity(Entity entity) {
        EntityType<?> type = entity.getType();
        return type == RUMIA.get()
                || type == CIRNO.get()
                || type == FAIRY_BLUE.get()
                || type == FAIRY_GREEN.get()
                || type == FAIRY_PURPLE.get()
                || type == FAIRY_RED.get()
                || type == FAIRY_YELLOW.get()
                || type == MEIRIN.get()
                || type == PATCHOULI.get()
                || type == SAKUYA.get()
                || type == REMILIA.get()
                || type == FLANDRE.get()
                || type == FLANDRE_CLONE.get();
    }
    public static boolean isTouhouBoss(Entity entity) {
        EntityType<?> type = entity.getType();
        return type == REIMU.get()
                || type == MARISA.get()
                || type == RUMIA.get()
                || type == CIRNO.get()
                || type == MEIRIN.get()
                || type == PATCHOULI.get()
                || type == SAKUYA.get()
                || type == REMILIA.get()
                || type == FLANDRE.get();
    }
    public static boolean isFriendly(Entity entity) {
        EntityType<?> type = entity.getType();
        return type == RUMIA_FRIENDLY.get()
                || type == CIRNO_FRIENDLY.get()
                || type == MEIRIN_FRIENDLY.get()
                || type == PATCHOULI_FRIENDLY.get()
                || type == REMILIA_FRIENDLY.get()
                || type == FLANDRE_FRIENDLY.get()
                || type == FLANDRE_FRIENDLY_CLONE.get();
    }

    @SubscribeEvent
    public static void onDrops(LivingDropsEvent event) {

        if (!(event.getSource().getEntity() instanceof Player player))
            return;

        if (event.getEntity().getType() == Touhou_World_Entities.RUMIA.get()) {
            rumiaDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.CIRNO.get()) {
            cirnoDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.MEIRIN.get()) {
            meirinDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.PATCHOULI.get()) {
            patchouliDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.SAKUYA.get()) {
            sakuyaDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.REMILIA.get()) {
            remiliaDorp(event);
        }
        if (event.getEntity().getType() == Touhou_World_Entities.FLANDRE.get()) {
            flandreDorp(event);
        }
    }



    public static void rumiaDorp(LivingDropsEvent event) {
        // Season Drops
        if (SeasonManager.isHalloween()) {
            event.getDrops().clear();

            event.getDrops().add(
                    new ItemEntity(
                            event.getEntity().level(),
                            event.getEntity().getX(),
                            event.getEntity().getY(),
                            event.getEntity().getZ(),
                            new ItemStack(Touhou_World_Items.RUMIA_BADGE_HALLOWEEN.get())
                    )
            );
            for (int i = 0; i < 3; i++) {
                event.getDrops().add(
                        new ItemEntity(
                                event.getEntity().level(),
                                event.getEntity().getX(),
                                event.getEntity().getY(),
                                event.getEntity().getZ(),
                                new ItemStack(Touhou_World_Items.CANDY.get())
                        )
                );
            }
            if (event.getSource().getEntity() instanceof ServerPlayer sp) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "killed_rumia_halloween")
                        ),
                        "triggered"
                );
            }
        }
        if (SeasonManager.isWinter()) {
            event.getDrops().clear();

            event.getDrops().add(
                    new ItemEntity(
                            event.getEntity().level(),
                            event.getEntity().getX(),
                            event.getEntity().getY(),
                            event.getEntity().getZ(),
                            new ItemStack(Touhou_World_Items.RUMIA_BADGE_WINTER.get())
                    )
            );
            if (event.getSource().getEntity() instanceof ServerPlayer sp) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "killed_rumia_winter")
                        ),
                        "triggered"
                );
            }
        }
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }



    public static void cirnoDorp(LivingDropsEvent event) {
        // Season Drops
        if (SeasonManager.isHalloween()) {
            event.getDrops().clear();

            event.getDrops().add(
                    new ItemEntity(
                            event.getEntity().level(),
                            event.getEntity().getX(),
                            event.getEntity().getY(),
                            event.getEntity().getZ(),
                            new ItemStack(Touhou_World_Items.CIRNO_BADGE_HALLOWEEN.get())
                    )
            );
            for (int i = 0; i < 3; i++) {
                event.getDrops().add(
                        new ItemEntity(
                                event.getEntity().level(),
                                event.getEntity().getX(),
                                event.getEntity().getY(),
                                event.getEntity().getZ(),
                                new ItemStack(Touhou_World_Items.CANDY.get())
                        )
                );
            }
            if (event.getSource().getEntity() instanceof ServerPlayer sp) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "killed_cirno_halloween")
                        ),
                        "triggered"
                );
            }
        }
        if (SeasonManager.isWinter()) {
            event.getDrops().clear();

            event.getDrops().add(
                    new ItemEntity(
                            event.getEntity().level(),
                            event.getEntity().getX(),
                            event.getEntity().getY(),
                            event.getEntity().getZ(),
                            new ItemStack(Touhou_World_Items.CIRNO_BADGE_WINTER.get())
                    )
            );
            if (event.getSource().getEntity() instanceof ServerPlayer sp) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "killed_cirno_winter")
                        ),
                        "triggered"
                );
            }
        }
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }

    public static void meirinDorp(LivingDropsEvent event) {
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }

    public static void patchouliDorp(LivingDropsEvent event) {
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }

    public static void sakuyaDorp(LivingDropsEvent event) {
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }
    public static void remiliaDorp(LivingDropsEvent event) {
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }
    public static void flandreDorp(LivingDropsEvent event) {
        // Gacha Ticket
        event.getDrops().add(
                new ItemEntity(
                        event.getEntity().level(),
                        event.getEntity().getX(),
                        event.getEntity().getY(),
                        event.getEntity().getZ(),
                        new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
                )
        );
    }


}
