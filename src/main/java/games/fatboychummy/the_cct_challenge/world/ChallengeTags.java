package games.fatboychummy.the_cct_challenge.world;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ChallengeTags {
    public static final TagKey<Block> USABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("useable")
    );
    public static final TagKey<Block> PLACEABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("placeable")
    );
    public static final TagKey<Block> BREAKABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("breakable")
    );

    // Must be assigned to an item and given manually.
    public static final TagKey<Item> BYPASSING_ITEMS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("bypassing")
    );

    public static final TagKey<Item> ENCHANTABLE_AXES = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/axes")
    );
    public static final TagKey<Item> ENCHANTABLE_PICKAXES = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/pickaxes")
    );
    public static final TagKey<Item> ENCHANTABLE_HOES = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/hoes")
    );
    public static final TagKey<Item> ENCHANTABLE_SHOVELS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/shovels")
    );
    public static final TagKey<Item> ENCHANTABLE_SWORDS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/swords")
    );
    public static final TagKey<Item> ENCHANTABLE_BOWS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/bows")
    );
    public static final TagKey<Item> ENCHANTABLE_HELMETS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/helmets")
    );
    public static final TagKey<Item> ENCHANTABLE_CHESTPLATES = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/chestplates")
    );
    public static final TagKey<Item> ENCHANTABLE_LEGGINGS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/leggings")
    );
    public static final TagKey<Item> ENCHANTABLE_BOOTS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("enchantable/boots")
    );

}
