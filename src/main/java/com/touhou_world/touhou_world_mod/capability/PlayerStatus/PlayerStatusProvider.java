package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class PlayerStatusProvider implements ICapabilitySerializable<CompoundTag> {

    private final PlayerStatus instance = new PlayerStatus();
    private final LazyOptional<IPlayerStatus> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == PlayerStatusCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        int[] status = instance.getAll();

        for (int i = 0; i < status.length; i++) {
            tag.putInt("status" + i, status[i]);
        }

        float comReimu = instance.getCompatibilityReimu();
        tag.putFloat("com_reimu", comReimu);

        float comMarisa = instance.getCompatibilityMarisa();
        tag.putFloat("com_marisa", comMarisa);

        float comRumia = instance.getCompatibilityRumia();
        tag.putFloat("com_rumia", comRumia);

        float comCirno = instance.getCompatibilityCirno();
        tag.putFloat("com_cirno", comCirno);

        float comMeirin = instance.getCompatibilityMeirin();
        tag.putFloat("com_meirin", comMeirin);

        float comPatchouli = instance.getCompatibilityPatchouli();
        tag.putFloat("com_patchouli", comPatchouli);

        float comSakuya = instance.getCompatibilitySakuya();
        tag.putFloat("com_sakuya", comSakuya);

        float comRemilia = instance.getCompatibilityRemilia();
        tag.putFloat("com_remilia", comRemilia);

        float comFlandre = instance.getCompatibilityFlandre();
        tag.putFloat("com_flandre", comFlandre);

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        for (int i = 0; i < 8; i++) {
            instance.setStatus(i, tag.getInt("status" + i));
        }
        instance.setCompatibilityReimu(tag.getFloat("com_reimu"));
        instance.setCompatibilityMarisa(tag.getFloat("com_marisa"));
        instance.setCompatibilityRumia(tag.getFloat("com_rumia"));
        instance.setCompatibilityCirno(tag.getFloat("com_cirno"));
        instance.setCompatibilityMeirin(tag.getFloat("com_meirin"));
        instance.setCompatibilityPatchouli(tag.getFloat("com_patchouli"));
        instance.setCompatibilitySakuya(tag.getFloat("com_sakuya"));
        instance.setCompatibilityRemilia(tag.getFloat("com_remilia"));
        instance.setCompatibilityFlandre(tag.getFloat("com_flandre"));
    }
}