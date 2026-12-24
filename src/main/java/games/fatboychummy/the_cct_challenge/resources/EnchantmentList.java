package games.fatboychummy.the_cct_challenge.resources;

import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Stores individual rows (levels) of enchantments, with ability to split by tool type.
 */
public class EnchantmentList {
    private final Set<EnchantmentEntry> enchantments = new HashSet<>();
    private final ProgressionData progressionData;
    private final int enchantmentLimit;

    public EnchantmentList(int breakWeight, int failChance, int weakWeight, int strongWeight, int enchantmentLimit, int enchantmentTime, int threshold) {
        progressionData = new ProgressionData(
                breakWeight,
                failChance,
                weakWeight,
                strongWeight,
                enchantmentTime,
                threshold
        );
        this.enchantmentLimit = enchantmentLimit;
    }

    public ProgressionData getProgressionData() {
        return progressionData;
    }

    @NotNull
    public String toString() {
        StringBuilder builder = new StringBuilder()
                .append(" Weights: [B:")
                .append(progressionData.breakWeight())
                .append("|F:")
                .append(progressionData.failWeight())
                .append("|W:")
                .append(progressionData.weakWeight())
                .append("|S:")
                .append(progressionData.strongWeight())
                .append("]\n Limit: ")
                .append(enchantmentLimit)
                .append("\n");

        for (EnchantmentEntry enchantment : enchantments) {
            builder.append(enchantment.toString());
        }

        return builder.toString();
    }

    public void addEntry(EnchantmentEntry entry) {
        enchantments.add(entry);
    }

    public void addEntries(List<EnchantmentEntry> entries) {
        enchantments.addAll(entries);
    }

    public List<EnchantmentEntry> getEnchantments(EnchantmentData.ItemType type) {
        List<EnchantmentEntry> selected = new ArrayList<>();

        for (EnchantmentEntry entry : enchantments) {
            if (entry.appliesTo().contains(type)) {
                selected.add(entry);
            }
        }

        return selected;
    }

    public List<EnchantmentEntry> getEnchantments(EnchantmentData.ItemType type, ProgressionData.StrengthType strength) {
        boolean strong = strength == ProgressionData.StrengthType.STRONG;
        List<EnchantmentEntry> selected = new ArrayList<>();

        for (EnchantmentEntry entry : enchantments) {
            if (strong == entry.strong() && (entry.appliesTo().contains(type) || entry.appliesTo().contains(EnchantmentData.ItemType.ANY))) {
                selected.add(entry);
            }
        }

        return selected;
    }

    public ProgressionData.StrengthType rollStrength(RandomSource random) {
        return progressionData.roll(random);
    }

    @Nullable
    public EnchantmentEntry rollEnchantment(RandomSource random, EnchantmentData.ItemType type, ProgressionData.StrengthType strength) {
        List<EnchantmentEntry> list = getEnchantments(type, strength);

        if (list.isEmpty()) {
            return null;
        }

        return list.get(random.nextInt(0, list.size()));
    }

    public int getEnchantmentLimitFor(EnchantmentData.ItemType type) {
        return switch (type) {
            case HELMET, CHESTPLATE, LEGGINGS, BOOTS -> enchantmentLimit * 2;
            default -> enchantmentLimit;
        };
    }
}
