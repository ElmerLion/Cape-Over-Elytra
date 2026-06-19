package com.hideelytraforcape.mixin;

import com.hideelytraforcape.CapeVisibility;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WingsLayer.class)
public abstract class WingsLayerMixin {
    @Shadow
    @Final
    private EquipmentLayerRenderer equipmentRenderer;

    @Inject(
        method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void hideEquippedElytraWhenCapeIsAvailable(
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        int packedLight,
        HumanoidRenderState renderState,
        float limbSwing,
        float partialTick,
        CallbackInfo ci
    ) {
        if (renderState instanceof AvatarRenderState avatarRenderState && CapeVisibility.shouldRenderCapeInstead(
            avatarRenderState,
            CapeVisibility.hasEquipmentLayer(
                avatarRenderState.chestEquipment,
                ((EquipmentLayerRendererAccessor) this.equipmentRenderer).hideelytraforcape$getEquipmentAssets(),
                EquipmentClientInfo.LayerType.WINGS
            )
        )) {
            ci.cancel();
        }
    }
}
