package dev.pvpscale;

import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public final class ScaleConfig {
    private static final Path FILE = Path.of("config", "pvp-item-scale.properties");
    private static final Map<String, Float> SCALES = new ConcurrentHashMap<>();
    private static volatile boolean loaded;

    private ScaleConfig() {}

    public static void load() {
        SCALES.clear();
        try {
            Files.createDirectories(FILE.getParent());
            if (Files.exists(FILE)) {
                Properties properties = new Properties();
                try (InputStream in = Files.newInputStream(FILE)) {
                    properties.load(in);
                }
                for (String key : properties.stringPropertyNames()) {
                    try {
                        SCALES.put(key, clamp(Float.parseFloat(properties.getProperty(key))));
                    } catch (NumberFormatException ignored) {
                        // Ignore malformed individual entries instead of preventing startup.
                    }
                }
            }
        } catch (IOException exception) {
            System.err.println("[PvP Item Scale] Could not load config: " + exception.getMessage());
        }
        loaded = true;
    }

    public static float getScale(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return 1.0f;
        String id = Registries.ITEM.getId(stack.getItem()).toString();
        return SCALES.getOrDefault(id, 1.0f);
    }

    public static float getScale(String itemId) {
        return SCALES.getOrDefault(itemId, 1.0f);
    }

    public static void setScale(String itemId, float scale) {
        SCALES.put(itemId, clamp(scale));
        save();
    }

    public static Map<String, Float> snapshot() {
        return Map.copyOf(SCALES);
    }

    public static float clamp(float value) {
        if (!Float.isFinite(value)) return 1.0f;
        return Math.max(0.25f, Math.min(2.0f, value));
    }

    public static void save() {
        if (!loaded) return;
        try {
            Files.createDirectories(FILE.getParent());
            Properties properties = new Properties();
            SCALES.forEach((key, value) -> properties.setProperty(key, Float.toString(value)));
            try (OutputStream out = Files.newOutputStream(FILE)) {
                properties.store(out, "PvP Item Scale - per-item first-person scale");
            }
        } catch (IOException exception) {
            System.err.println("[PvP Item Scale] Could not save config: " + exception.getMessage());
        }
    }

    public static String displayName(String id) {
        Identifier identifier = Identifier.tryParse(id);
        if (identifier == null) return id;
        return Registries.ITEM.get(identifier).getName().getString();
    }
}
