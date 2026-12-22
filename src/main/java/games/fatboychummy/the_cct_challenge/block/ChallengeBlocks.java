package games.fatboychummy.the_cct_challenge.block;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.block.block_entities.ChallengeBlockEntityTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ChallengeBlocks {
    public static final Block MECHANIZED_ENCHANTER = registerBlock(
            "mechanized_enchanter",
            new MechanizedEnchanterBlock(BlockBehaviour.Properties.copy(Blocks.ENCHANTING_TABLE))
    );

    private static Block registerBlock(String name, Block block) {
        Registry.register(
                BuiltInRegistries.ITEM,
                TheCCTChallenge.id(name),
                new BlockItem(block, new Item.Properties())
        );
        return Registry.register(
                BuiltInRegistries.BLOCK,
                TheCCTChallenge.id(name),
                block
        );
    }

    public static void init() {
        TheCCTChallenge.LOGGER.info("Registering blocks for The CC:T Challenge.");
        ChallengeBlockEntityTypes.init();
    }
}
