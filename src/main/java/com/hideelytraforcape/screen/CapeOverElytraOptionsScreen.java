package com.hideelytraforcape.screen;

import com.hideelytraforcape.CapeRenderMode;
import com.hideelytraforcape.ModConfig;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class CapeOverElytraOptionsScreen extends OptionsSubScreen {
    private static final Component TITLE = Component.translatable("text.hideelytraforcape.screen.title");
    private static final Component DESCRIPTION = Component.translatable("text.hideelytraforcape.screen.description");
    private static final Component BEHAVIOR = Component.translatable("text.hideelytraforcape.option.behavior");

    public CapeOverElytraOptionsScreen(Screen lastScreen, Options options) {
        super(lastScreen, options, TITLE);
    }

    @Override
    protected void addOptions() {
        this.list.addHeader(DESCRIPTION);
        this.list.addSmall(List.of(
            CycleButton.builder(CapeRenderMode::label, ModConfig.get().renderMode())
                .withValues(CapeRenderMode.values())
                .create(BEHAVIOR, (button, value) -> ModConfig.get().setRenderMode(value))
        ));
    }
}
