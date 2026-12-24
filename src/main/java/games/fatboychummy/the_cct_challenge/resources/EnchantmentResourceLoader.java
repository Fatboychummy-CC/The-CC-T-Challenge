package games.fatboychummy.the_cct_challenge.resources;

import com.google.gson.*;
import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.Reader;
import java.util.*;

public class EnchantmentResourceLoader extends SimplePreparableReloadListener<EnchantmentData> implements IdentifiableResourceReloadListener {
    private static final String PROGRESSION = "enchanting/progression.json";
    private static final String ENCHANTMENTS = "enchanting/enchantments";
    private static final String ENCHANTABLE = "enchantable";
    public static EnchantmentData DATA = new EnchantmentData();

    public static void init() {
        ResourceManagerHelper.get(PackType.SERVER_DATA)
                .registerReloadListener(new EnchantmentResourceLoader());
    }

    @Override
    @NotNull
    protected EnchantmentData prepare(ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        EnchantmentData data = new EnchantmentData();

        TheCCTChallenge.LOGGER.info("BEGIN LOAD ENCHANTMENT DATA");

        loadProgression(data, resourceManager);
        loadEnchantments(data, resourceManager);

        TheCCTChallenge.LOGGER.info("Loaded computer enchantment data:\n{}", data.toString());

        return data;
    }

    private static String formatResourceError(ResourceLocation location, String reason) {
        return location.getPath() + ": " + reason;
    }

    private static void loadEnchantments(EnchantmentData data, ResourceManager resourceManager) {
        Map<ResourceLocation, Resource> enchantmentResources = resourceManager.listResources(
                ENCHANTMENTS,
                location -> location.getNamespace().endsWith(TheCCTChallenge.MOD_ID) && location.getPath().endsWith(".json")
        );
        Map<ResourceLocation, Resource> enchantableResources = resourceManager.listResources(
                ENCHANTABLE,
                location -> location.getNamespace().endsWith(TheCCTChallenge.MOD_ID) && location.getPath().endsWith(".json")
        );

        for (Map.Entry<ResourceLocation, Resource> resource : enchantmentResources.entrySet()) {
            loadEnchantment(data, resource);
        }
    }

    private static void loadEnchantment(EnchantmentData data, Map.Entry<ResourceLocation, Resource> resource) {
        try (Reader reader = resource.getValue().openAsReader()) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();

            if (root.has("enchantments") == root.has("enchantment"))
                throw new JsonParseException(formatResourceError(resource.getKey(), "Specification requires 'enchantments' xor 'enchantment'"));
            if (root.has("enchantments") && !root.get("enchantments").isJsonArray())
                throw new JsonParseException(formatResourceError(resource.getKey(), "'enchantments' must be an array of strings."));
            if (!root.has("availability") || !root.get("availability").isJsonArray())
                throw new JsonParseException(formatResourceError(resource.getKey(), "'object' must be an array of objects."));
            if (!root.has("applies_to") || !root.get("applies_to").isJsonArray())
                throw new JsonParseException(formatResourceError(resource.getKey(), "'applies_to' must be an array of strings."));

            List<String> enchantments = new ArrayList<>();
            Set<EnchantmentData.ItemType> appliesTo = new HashSet<>();

            if (root.has("enchantments"))
                for (JsonElement obj : root.getAsJsonArray("enchantments"))
                    enchantments.add(obj.getAsString());
            else
                enchantments.add(root.get("enchantment").getAsString());

            for (JsonElement e : root.getAsJsonArray("applies_to")) {
                appliesTo.add(
                        switch (e.getAsString()) {
                            case EnchantmentData.AXE_TAG -> EnchantmentData.ItemType.AXE;
                            case EnchantmentData.PICKAXE_TAG -> EnchantmentData.ItemType.PICKAXE;
                            case EnchantmentData.SHOVEL_TAG -> EnchantmentData.ItemType.SHOVEL;
                            case EnchantmentData.HOE_TAG -> EnchantmentData.ItemType.HOE;
                            case EnchantmentData.SWORD_TAG -> EnchantmentData.ItemType.SWORD;
                            case EnchantmentData.BOW_TAG -> EnchantmentData.ItemType.BOW;
                            case EnchantmentData.HELMET_TAG -> EnchantmentData.ItemType.HELMET;
                            case EnchantmentData.CHESTPLATE_TAG -> EnchantmentData.ItemType.CHESTPLATE;
                            case EnchantmentData.LEGGINGS_TAG -> EnchantmentData.ItemType.LEGGINGS;
                            case EnchantmentData.BOOTS_TAG -> EnchantmentData.ItemType.BOOTS;
                            case "all" -> EnchantmentData.ItemType.ANY;
                            default -> throw new JsonParseException(formatResourceError(resource.getKey(), "Unknown value in 'applies_to': " + e.getAsString()));
                        }
                );
            }

            for (JsonElement availabilityElement : root.getAsJsonArray("availability")) {
                loadSingleAvailability(data, availabilityElement, enchantments, appliesTo);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + resource.getKey().getPath(), e);
        }
    }

    private static Enchantment getEnchantment(String id) {
        ResourceLocation identifier = ResourceLocation.tryParse(id);
        if (identifier == null)
            throw new IllegalArgumentException("Invalid enchantment ID: " + id);

        Enchantment enchantment = BuiltInRegistries.ENCHANTMENT.get(identifier);

        if (enchantment == null)
            throw new IllegalArgumentException("Unknown enchantment ID: " + id);

        return enchantment;
    }

    private static void loadSingleAvailability(
            EnchantmentData data,
            JsonElement element,
            List<String> enchantments,
            Set<EnchantmentData.ItemType> appliesTo
    ) {
        if (!element.isJsonObject())
            throw new JsonParseException("Elements in 'availability' must be objects.");
        JsonObject object = element.getAsJsonObject();

        if (!object.has("type") || !object.has("strength"))
            throw new JsonParseException("Objects in 'availability' must have 'type', and 'strength'");
        if (!object.has("min_level") && !object.has("max_level"))
            throw new JsonParseException("Objects in 'availability' must have at least one of 'min_level' and 'max_level'");

        int min = object.has("min_level") ? object.get("min_level").getAsInt() : 0;
        int max = object.has("max_level") ? object.get("max_level").getAsInt() : data.numLevels();
        int strength = object.get("strength").getAsInt();
        boolean strong = object.get("type").getAsString().equals("strong");

        List<EnchantmentEntry> enchantmentEntries = new ArrayList<>();
        for (String enchantment : enchantments) {
            enchantmentEntries.add(
                    new EnchantmentEntry(
                            enchantment,
                            getEnchantment(enchantment),
                            strength,
                            strong,
                            appliesTo
                    )
            );
        }

        for (int i = min - 1; i < max; i++) {
            EnchantmentList list = data.getLevel(i);

            list.addEntries(enchantmentEntries);
        }
    }

    private static void loadProgression(EnchantmentData data, ResourceManager resourceManager) {
        Resource progressionResource = resourceManager.getResource(
                new ResourceLocation(TheCCTChallenge.MOD_ID, PROGRESSION)
        ).orElseThrow(() -> new IllegalStateException("Missing progression.json"));

        try (Reader reader = progressionResource.openAsReader()) {
            JsonElement rootElement = JsonParser.parseReader(reader);
            if (!rootElement.isJsonObject())
                throw new JsonParseException("File should be encapsulated as a json object containing a single 'levels' entry.");
            JsonObject root = rootElement.getAsJsonObject();

            if (!root.has("levels") || !root.get("levels").isJsonArray())
                throw new JsonParseException("Requires root-level array 'levels'");

            JsonArray levels = root.getAsJsonArray("levels");

            for (JsonElement element : levels) {
                if (!element.isJsonObject())
                    throw new JsonParseException("Elements of 'levels' must be json objects.");
                JsonObject level = element.getAsJsonObject();

                int breakChance = level.get("break_chance").getAsInt();
                int failChance = level.get("fail_chance").getAsInt();
                int weakChance = level.get("weak_chance").getAsInt();
                int strongChance = level.get("strong_chance").getAsInt();
                int limit = level.get("enchantment_limit").getAsInt();
                int time = level.get("enchantment_time").getAsInt();
                int threshold = level.get("threshold").getAsInt();

                data.putLevel(
                        new EnchantmentList(breakChance, failChance, weakChance, strongChance, limit, time, threshold)
                );
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load progression.json", e);
        }
    }

    @Override
    protected void apply(EnchantmentData object, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        DATA = object;
    }

    @Override
    public ResourceLocation getFabricId() {
        return TheCCTChallenge.id("computer_enchantment_resources");
    }
}
