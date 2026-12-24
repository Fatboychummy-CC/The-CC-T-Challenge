package games.fatboychummy.the_cct_challenge.resources;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * An individual enchantment.
 */
public record EnchantmentEntry(String name, int strength, boolean strong, Set<EnchantmentData.ItemType> appliesTo) {
    public static final EnchantmentEntry NONE = new EnchantmentEntry("NONE", 0, false, new HashSet<>());

    @NotNull
    public String toString() {
        String[] parts = name.split(":");
        String translationString = "enchantment." + parts[0] + "." + parts[1];
        StringBuilder builder = new StringBuilder()
                .append("  ")
                .append(Component.translatable(translationString).getString())
                .append(" ")
                .append(strength)
                .append(" (")
                .append(strong?"strong":"weak")
                .append("):\n");

        for (EnchantmentData.ItemType applies : appliesTo) {
            builder.append("   -> ")
                    .append(applies.name())
                    .append("\n");
        }

        return builder.toString();
    }
}
