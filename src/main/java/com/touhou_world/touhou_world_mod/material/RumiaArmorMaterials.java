package com.touhou_world.touhou_world_mod.material;

import com.google.common.base.Supplier;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public enum RumiaArmorMaterials implements ArmorMaterial {

    RUMIA_S_CLOTHES("rumia_s_clothes", 420,
            new int[]{3, 6, 8, 3}, // boots, leggings, chest, helmet
            18,
            SoundEvents.ARMOR_EQUIP_IRON,
            2.0F,
            0.1F,
            () -> Ingredient.of(Touhou_World_Items.RUMIA_BADGE.get())
    );

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};

    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    RumiaArmorMaterials(String name, int durabilityMultiplier,
                        int[] slotProtections, int enchantmentValue,
                        SoundEvent equipSound, float toughness,
                        float knockbackResistance,
                        Supplier<Ingredient> repairIngredient) {

        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.slotProtections = slotProtections;
        this.enchantmentValue = enchantmentValue;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return HEALTH_PER_SLOT[type.getSlot().getIndex()] * durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return slotProtections[type.getSlot().getIndex()];
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public String getName() {
        return "touhou_world:" + name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}
