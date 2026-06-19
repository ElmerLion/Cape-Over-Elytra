package com.hideelytraforcape.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeLayer.class)
public abstract class CapeLayerMixin {
    @Shadow
    @Final
    private HumanoidModel<AvatarRenderState> model;

    @Shadow
    private boolean hasLayer(ItemStack stack, EquipmentClientInfo.LayerType layerType) {
        throw new AssertionError();
    }

    @Inject(
        method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void renderCapeWhenElytraIsEquipped(
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        int packedLight,
        AvatarRenderState renderState,
        float limbSwing,
        float partialTick,
        CallbackInfo ci
    ) {
        if (!shouldShowCapeInstead(renderState)) {
            return;
        }

        poseStack.pushPose();
        if (this.hasLayer(renderState.chestEquipment, EquipmentClientInfo.LayerType.HUMANOID)) {
            poseStack.translate(0.0F, -0.053125F, 0.06875F);
        }

        submitNodeCollector.submitModel(
            this.model,
            renderState,
            poseStack,
            RenderTypes.armorCutoutNoCull(renderState.skin.cape().texturePath()),
            packedLight,
            OverlayTexture.NO_OVERLAY,
            renderState.outlineColor,
            (ModelFeatureRenderer.CrumblingOverlay) null
        );
        poseStack.popPose();
        ci.cancel();
    }

    private static boolean shouldShowCapeInstead(AvatarRenderState renderState) {
        return renderState.showCape
            && renderState.skin != null
            && renderState.skin.cape() != null
            && renderState.chestEquipment.is(Items.ELYTRA);
    }
}
