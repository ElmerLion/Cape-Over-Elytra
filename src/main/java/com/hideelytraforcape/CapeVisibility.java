package com.hideelytraforcape;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.Equippable;

import java.util.Optional;

public final class CapeVisibility {
    private CapeVisibility() {
    }

    public static boolean shouldRenderCapeInstead(AvatarRenderState renderState, boolean chestHasWings) {
        return !renderState.isInvisible
            && renderState.showCape
            && renderState.skin != null
            && renderState.skin.cape() != null
            && chestHasWings
            && ModConfig.get().renderMode().shouldRenderCape(renderState);
    }

    public static boolean hasEquipmentLayer(
        ItemStack stack,
        EquipmentAssetManager equipmentAssets,
        EquipmentClientInfo.LayerType layerType
    ) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null) {
            return false;
        }

        Optional<ResourceKey<EquipmentAsset>> assetId = equippable.assetId();
        if (assetId.isEmpty()) {
            return false;
        }

        return !equipmentAssets.get(assetId.get()).getLayers(layerType).isEmpty();
    }
}
