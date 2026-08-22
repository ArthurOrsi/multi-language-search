package net.arthurorsi.multilanguagesearch.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.io.BufferedReader;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class MultiLanguageSearchIndex {
    private static final Map<String, List<String>> TERMS_BY_KEY = new HashMap<>();
    private static boolean loaded;

    private MultiLanguageSearchIndex() {
    }

    public static void invalidate() {
        loaded = false;
        TERMS_BY_KEY.clear();
    }

    public static Collection<String> termsFor(ItemStack stack) {
        ensureLoaded();
        if (stack.isEmpty()) {
            return List.of();
        }

        return termsFor(stack.getItem());
    }

    public static Collection<String> termsFor(Item item) {
        ensureLoaded();
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        String key = item.getDescriptionId();
        Set<String> terms = new LinkedHashSet<>();

        terms.add(id.toString());
        terms.add(id.getNamespace());
        terms.add(id.getPath().replace('_', ' '));
        terms.add(id.getPath());
        terms.addAll(TERMS_BY_KEY.getOrDefault(key, List.of()));

        return terms;
    }

    private static void ensureLoaded() {
        if (loaded) {
            return;
        }

        loaded = true;
        ResourceManager manager = Minecraft.getInstance().getResourceManager();
        Map<Identifier, Resource> languageFiles = manager.listResources("lang", MultiLanguageSearchIndex::isLanguageFile);

        for (Resource resource : languageFiles.values()) {
            readLanguageFile(resource);
        }
    }

    private static boolean isLanguageFile(Identifier id) {
        String path = id.getPath();
        return path.startsWith("lang/") && path.endsWith(".json");
    }

    private static void readLanguageFile(Resource resource) {
        try (BufferedReader reader = resource.openAsReader()) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
                if (!entry.getKey().startsWith("item.") && !entry.getKey().startsWith("block.")) {
                    continue;
                }
                if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isString()) {
                    continue;
                }
                addTerm(entry.getKey(), entry.getValue().getAsString());
            }
        } catch (Exception ignored) {
            // Broken lang files should not break the creative search screen.
        }
    }

    private static void addTerm(String key, String value) {
        String cleaned = normalize(value);
        if (cleaned.isBlank()) {
            return;
        }

        TERMS_BY_KEY.computeIfAbsent(key, ignored -> new ArrayList<>()).add(cleaned);
    }

    private static String normalize(String value) {
        String normalized = Normalizer.normalize(value, Normalizer.Form.NFD);
        return normalized
                .replaceAll("\\p{M}", "")
                .replace('_', ' ')
                .toLowerCase(Locale.ROOT)
                .trim();
    }
}
