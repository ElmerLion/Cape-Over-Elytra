package com.hideelytraforcape.mixin;

import com.hideelytraforcape.CapeVisibility;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeLayer.class)
public abstract class CapeLayerMixin extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    protected CapeLayerMixin(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> renderLayerParent) {
        super(renderLayerParent);
    }

    @Inject(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void renderCapeWhenElytraIsEquipped(
        PoseStack poseStack,
        MultiBufferSource multiBufferSource,
        int packedLight,
        AbstractClientPlayer player,
        float limbSwing,
        float limbSwingAmount,
        float partialTick,
        float ageInTicks,
        float netHeadYaw,
        float headPitch,
        CallbackInfo ci
    ) {
        if (!CapeVisibility.shouldRenderCapeInstead(player)) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.0F, 0.0F, 0.125F);

        double cloakX = Mth.lerp(partialTick, player.xCloakO, player.xCloak) - Mth.lerp(partialTick, player.xo, player.getX());
        double cloakY = Mth.lerp(partialTick, player.yCloakO, player.yCloak) - Mth.lerp(partialTick, player.yo, player.getY());
        double cloakZ = Mth.lerp(partialTick, player.zCloakO, player.zCloak) - Mth.lerp(partialTick, player.zo, player.getZ());
        float bodyRot = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
        double sinBodyRot = Mth.sin(bodyRot * (float) (Math.PI / 180.0));
        double cosBodyRot = -Mth.cos(bodyRot * (float) (Math.PI / 180.0));
        float verticalSwing = Mth.clamp((float) cloakY * 10.0F, -6.0F, 32.0F);
        float forwardSwing = Mth.clamp((float) (cloakX * sinBodyRot + cloakZ * cosBodyRot) * 100.0F, 0.0F, 150.0F);
        float sidewaysSwing = Mth.clamp((float) (cloakX * cosBodyRot - cloakZ * sinBodyRot) * 100.0F, -20.0F, 20.0F);
        float bob = Mth.lerp(partialTick, player.oBob, player.bob);

        verticalSwing += Mth.sin(Mth.lerp(partialTick, player.walkDistO, player.walkDist) * 6.0F) * 32.0F * bob;
        if (player.isCrouching()) {
            verticalSwing += 25.0F;
        }

        poseStack.mulPose(Axis.XP.rotationDegrees(6.0F + forwardSwing / 2.0F + verticalSwing));
        poseStack.mulPose(Axis.ZP.rotationDegrees(sidewaysSwing / 2.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - sidewaysSwing / 2.0F));

        PlayerSkin skin = player.getSkin();
        VertexConsumer vertexConsumer = multiBufferSource.getBuffer(RenderType.entitySolid(skin.capeTexture()));
        this.getParentModel().renderCloak(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        ci.cancel();
    }
}
