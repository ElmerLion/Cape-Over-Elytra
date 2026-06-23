package com.hideelytraforcape;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
        .getConfigDir()
        .resolve("hide-elytra-for-cape.json");
    private static final ModConfig INSTANCE = new ModConfig();

    private CapeRenderMode renderMode = CapeRenderMode.CAPE_OVER_ELYTRA;

    public static ModConfig get() {
        return INSTANCE;
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            INSTANCE.save();
            return;
        }

        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            StoredConfig storedConfig = GSON.fromJson(reader, StoredConfig.class);
            if (storedConfig != null && storedConfig.renderMode != null) {
                INSTANCE.renderMode = storedConfig.renderMode;
            }
        } catch (IOException | JsonParseException exception) {
            HideElytraForCapeClient.LOGGER.warn("Failed to load config from {}", CONFIG_PATH, exception);
            INSTANCE.save();
        }
    }

    public CapeRenderMode renderMode() {
        return this.renderMode;
    }

    public void setRenderMode(CapeRenderMode renderMode) {
        this.renderMode = renderMode;
        this.save();
    }

    private void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(new StoredConfig(this.renderMode), writer);
            }
        } catch (IOException exception) {
            HideElytraForCapeClient.LOGGER.warn("Failed to save config to {}", CONFIG_PATH, exception);
        }
    }

    private record StoredConfig(CapeRenderMode renderMode) {
    }
}
