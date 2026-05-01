package com.touhou_world.touhou_world_mod.armorItem;

import com.touhou_world.touhou_world_mod.client.layer.Touhou_World_ModelLayers;
import com.touhou_world.touhou_world_mod.client.model.armor.CirnoSClothes;
import com.touhou_world.touhou_world_mod.client.model.armor.RumiaSClothes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class CirnoSClothesArmorItem extends ArmorItem {

    public CirnoSClothesArmorItem(ArmorMaterial material, Type type, Properties props) {
        super(material, type, props);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "touhou_world:textures/models/armor/cirno_s_clothes.png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {

            private CirnoSClothes model;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(
                    LivingEntity entity,
                    ItemStack stack,
                    EquipmentSlot slot,
                    HumanoidModel<?> original) {

                if (model == null) {
                    model = new CirnoSClothes(
                            Minecraft.getInstance().getEntityModels().bakeLayer(Touhou_World_ModelLayers.CIRNO_S_CLOTHES)
                    );
                }

                // いったん全部非表示にしてから
                model.head.visible = false;
                model.hat.visible = false;
                model.body.visible = false;
                model.upper_part.visible = false;
                model.right_arm.visible = false;
                model.left_arm.visible = false;
                model.bottom.visible = false;
                model.right_leg.visible = false;
                model.left_leg.visible = false;
                model.right_shooe.visible = false;
                model.left_shooe.visible = false;

                // スロットごとに表示パーツを切り替え
                if (slot == EquipmentSlot.HEAD) {
                    model.hat.visible = true;
                }
                if (slot == EquipmentSlot.CHEST) {
                    model.upper_part.visible = true;
                    model.right_arm.visible = true;
                    model.left_arm.visible = true;
                }
                if (slot == EquipmentSlot.LEGS) {
                    model.bottom.visible = true;
                }
                if (slot == EquipmentSlot.FEET) {
                    model.right_shooe.visible = true;
                    model.left_shooe.visible = true;
                }

                return model;
            }

        });
    }
}
