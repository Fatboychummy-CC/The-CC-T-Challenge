package games.fatboychummy.the_cct_challenge.resources;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class EnchantmentData {
    public static final String PICKAXE_TAG = "the_cct_challenge:enchantable/pickaxes";
    public static final String AXE_TAG = "the_cct_challenge:enchantable/axes";
    public static final String SHOVEL_TAG = "the_cct_challenge:enchantable/shovels";
    public static final String HOE_TAG = "the_cct_challenge:enchantable/hoes";
    public static final String SWORD_TAG = "the_cct_challenge:enchantable/swords";
    public static final String BOW_TAG = "the_cct_challenge:enchantable/bows";
    public static final String BOOTS_TAG = "the_cct_challenge:enchantable/boots";
    public static final String LEGGINGS_TAG = "the_cct_challenge:enchantable/leggings";
    public static final String CHESTPLATE_TAG = "the_cct_challenge:enchantable/chestplates";
    public static final String HELMET_TAG = "the_cct_challenge:enchantable/helmets";

    public enum ItemType {
        PICKAXE,
        AXE,
        HOE,
        SHOVEL,
        SWORD,
        BOW,
        HELMET,
        CHESTPLATE,
        LEGGINGS,
        BOOTS,
        ANY;
    }

    private final ArrayList<EnchantmentList> levels = new ArrayList<>();
    public EnchantmentData() {}

    public EnchantmentList getLevel(int i) {
        if (i < 0 || i > levels.size())
            throw new IndexOutOfBoundsException("Woahg you're goin out of bounds there bud");

        return levels.get(i);
    }

    @NotNull
    public String toString() {
        StringBuilder builder = new StringBuilder()
                .append("<EnchantmentData ")
                .append(levels.size())
                .append(">:\n");

        for (int i = 0; i < levels.size(); i++) {
            EnchantmentList level = levels.get(i);
            builder.append("Level ")
                    .append(i)
                    .append(level.toString());
        }

        return builder.toString();
    }

    public int numLevels() {
        return levels.size();
    }

    public void putLevel(EnchantmentList list) {
        levels.add(list);
    }

    public void clear() {
        levels.clear();
    }

    public List<EnchantmentEntry> getEnchantmentsFor(int level, ItemType type) {
        if (level < 0 || level > levels.size())
            throw new IndexOutOfBoundsException("Woahg you're goin out of bounds there bud");

        return levels.get(level).getEnchantments(type);
    }
}
