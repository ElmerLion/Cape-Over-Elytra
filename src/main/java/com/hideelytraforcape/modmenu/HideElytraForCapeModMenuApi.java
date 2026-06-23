package com.hideelytraforcape.modmenu;

import com.hideelytraforcape.screen.CapeOverElytraOptionsScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.Minecraft;

public final class HideElytraForCapeModMenuApi implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new CapeOverElytraOptionsScreen(parent, Minecraft.getInstance().options);
    }
}
