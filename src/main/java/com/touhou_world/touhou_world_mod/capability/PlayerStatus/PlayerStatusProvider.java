package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColor;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletColor.IBulletColor;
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

        float comRumia = instance.getCompatibilityRumia();
        tag.putFloat("com_rumia", comRumia);

        float comCirno = instance.getCompatibilityCirno();
        tag.putFloat("com_cirno", comCirno);

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        for (int i = 0; i < 8; i++) {
            instance.setStatus(i, tag.getInt("status" + i));
        }
        instance.setCompatibilityRumia(tag.getFloat("com_rumia"));
        instance.setCompatibilityCirno(tag.getFloat("com_cirno"));
    }
}
// SyncCompatibilityCirnoPacket
// SyncCompatibilityCirnoToClientPacket