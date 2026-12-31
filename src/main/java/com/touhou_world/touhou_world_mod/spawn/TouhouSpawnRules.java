package com.touhou_world.touhou_world_mod.spawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.util.RandomSource;

import java.util.Random;

public class TouhouSpawnRules {
    private static final Random RAND = new Random();
    public static <T extends net.minecraft.world.entity.Entity> boolean fairyDaytimeRule(
            EntityType<T> type,
            ServerLevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random
    ) {
        // ServerLevelAccessor → Level を取得
        Level world = level.getLevel();

        TagKey<Biome> NOT_FAIRY = TagKey.create(
                Registries.BIOME,
                new ResourceLocation("touhou_world", "fairy_not_spawn")
        );

        Holder<Biome> biome = world.getBiome(pos);
        boolean isNotBiome = biome.is(NOT_FAIRY);

        // 昼間限定 (0〜12000 tick)
        boolean isDay = world.getDayTime() % 24000 < 12000;

        // 草・砂・雪ブロックの上限定
        boolean validBlock = world.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK)
                || world.getBlockState(pos.below()).is(Blocks.SAND)
                || world.getBlockState(pos.below()).is(Blocks.SNOW_BLOCK);

        // ★ 高さ条件
        int y = pos.getY();
        boolean validHeight = y >= 64;

        // 50%
        if (RAND.nextInt(100) > 50) {
            return false;
        }

        return isDay && validBlock && validHeight && !isNotBiome;
    }

    public static <T extends net.minecraft.world.entity.Entity> boolean rumiaDaytimeRule(
            EntityType<T> type,
            ServerLevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random
    ) {
        Level world = level.getLevel();

        // ✅ 森バイオーム限定
        TagKey<Biome> RUMIA_FOREST = TagKey.create(
                Registries.BIOME,
                new ResourceLocation("touhou_world", "rumia_spawn_forest")
        );

        Holder<Biome> biome = world.getBiome(pos);
        boolean isForest = biome.is(RUMIA_FOREST);

        // ✅ 明るさが低い場所（薄暗い）
        // 0〜15のうち、7以下くらいが「薄暗い」
        boolean isDark = world.getMaxLocalRawBrightness(pos) <= 10;

        // ✅ 地上（草・土・苔むした土など）
        boolean validGround =
                world.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK) ||
                        world.getBlockState(pos.below()).is(Blocks.DIRT) ||
                        world.getBlockState(pos.below()).is(Blocks.COARSE_DIRT) ||
                        world.getBlockState(pos.below()).is(Blocks.PODZOL) ||
                        world.getBlockState(pos.below()).is(Blocks.MOSS_BLOCK);

        // ★ 高さ条件
        int y = pos.getY();
        boolean validHeight = y >= 64;

        // 50%
        if (RAND.nextInt(100) > 50) {
            return false;
        }

        return isForest && isDark && validGround && validHeight;
    }

    public static <T extends Entity> boolean cirnoDaytimeRule(
            EntityType<T> type,
            ServerLevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random
    ) {
        Level world = level.getLevel();
        boolean isDay = world.getDayTime() % 24000 < 12000;

        TagKey<Biome> CIRNO_LAKE = TagKey.create(
                Registries.BIOME,
                new ResourceLocation("touhou_world", "cirno_spawn_lake")
        );

        boolean validIce =
                world.getBlockState(pos.below()).is(Blocks.ICE) ||
                        world.getBlockState(pos.below()).is(Blocks.BLUE_ICE) ||
                        world.getBlockState(pos.below()).is(Blocks.FROSTED_ICE) ||
                        world.getBlockState(pos.below()).is(Blocks.PACKED_ICE);

        Holder<Biome> biome = world.getBiome(pos);
        boolean isLake = biome.is(CIRNO_LAKE);

        // ★ 高さ条件
        int y = pos.getY();
        boolean validHeight = y >= 60;

        // 10%
        if (RAND.nextInt(100) > 20) {
            return false;
        }

        return isLake && isDay && validHeight && validIce;
    }

    public static <T extends net.minecraft.world.entity.Entity> boolean vengefulSpiritDaytimeRule(
            EntityType<T> type,
            ServerLevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random
    ) {
        Level world = level.getLevel();

        // ✅ ネザー限定
        boolean isNether = world.dimension() == Level.NETHER;

        // ネザーならどこでも湧いて OK（必要なら条件追加できる）
        return isNether;
    }
}
