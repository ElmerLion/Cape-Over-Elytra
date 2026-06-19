package com.hideelytraforcape;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.Items;

public final class CapeVisibility {
    private CapeVisibility() {
    }

    public static boolean shouldRenderCapeInstead(AbstractClientPlayer player) {
        PlayerSkin skin = player.getSkin();
        return !player.isInvisible()
            && player.isModelPartShown(PlayerModelPart.CAPE)
            && skin.capeTexture() != null
            && player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
    }
}
