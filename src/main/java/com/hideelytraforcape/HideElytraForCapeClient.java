package com.hideelytraforcape;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main client mod initializer for Cape Over Elytra.
 * This mod hides equipped elytra and shows the player's cape instead.
 */
public class HideElytraForCapeClient implements ClientModInitializer {
    public static final String MOD_ID = "hide-elytra-for-cape";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ModConfig.load();
        LOGGER.info("Cape Over Elytra loaded.");
    }
}
