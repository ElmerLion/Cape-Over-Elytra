package com.hideelytraforcape;

import com.google.gson.annotations.SerializedName;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;

public enum CapeRenderMode {
    @SerializedName("cape_over_elytra")
    CAPE_OVER_ELYTRA("text.hideelytraforcape.mode.cape_over_elytra") {
        @Override
        public boolean shouldRenderCape(AvatarRenderState renderState) {
            return true;
        }
    },
    @SerializedName("cape_unless_flying")
    CAPE_UNLESS_FLYING("text.hideelytraforcape.mode.cape_unless_flying") {
        @Override
        public boolean shouldRenderCape(AvatarRenderState renderState) {
            return !renderState.isFallFlying;
        }
    };

    private final String translationKey;

    CapeRenderMode(String translationKey) {
        this.translationKey = translationKey;
    }

    public Component label() {
        return Component.translatable(this.translationKey);
    }

    public abstract boolean shouldRenderCape(AvatarRenderState renderState);
}
