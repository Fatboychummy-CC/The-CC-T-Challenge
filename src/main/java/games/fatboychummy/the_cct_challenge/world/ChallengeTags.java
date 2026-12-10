package games.fatboychummy.the_cct_challenge.world;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ChallengeTags {
    public static final TagKey<Block> USABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("usable_blocks")
    );
    public static final TagKey<Block> PLACEABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("placeable_blocks")
    );
    public static final TagKey<Block> BREAKABLE_BLOCKS = TagKey.create(
            Registries.BLOCK,
            TheCCTChallenge.id("breakable_blocks")
    );

    // Must be assigned to an item and given manually.
    public static final TagKey<Item> BYPASSING_ITEMS = TagKey.create(
            Registries.ITEM,
            TheCCTChallenge.id("bypassing_item")
    );
}
