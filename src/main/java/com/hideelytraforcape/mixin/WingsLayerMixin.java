package com.hideelytraforcape.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WingsLayer.class)
public abstract class WingsLayerMixin {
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
        if (renderState instanceof AvatarRenderState avatarRenderState && shouldShowCapeInstead(avatarRenderState)) {
            ci.cancel();
        }
    }

    private static boolean shouldShowCapeInstead(AvatarRenderState renderState) {
        return renderState.showCape
            && renderState.skin != null
            && renderState.skin.cape() != null
            && renderState.chestEquipment.is(Items.ELYTRA);
    }
}
