package games.fatboychummy.the_cct_challenge.client.datagen;

import dan200.computercraft.api.ComputerCraftTags;
import games.fatboychummy.the_cct_challenge.world.ChallengeTags;
import dan200.computercraft.shared.ModRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ChallengeBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ChallengeBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        getOrCreateTagBuilder(ChallengeTags.USABLE_BLOCKS)
                .addOptionalTag(BlockTags.BUTTONS)
                .addOptionalTag(BlockTags.PRESSURE_PLATES)
                .addOptionalTag(BlockTags.WOODEN_DOORS)
                .addOptionalTag(BlockTags.WOODEN_TRAPDOORS)
                .addOptionalTag(BlockTags.FENCE_GATES)
                .addOptionalTag(BlockTags.CAMPFIRES)
                .addOptionalTag(BlockTags.BEDS)
                .add(Blocks.LEVER)
                .add(Blocks.REDSTONE_ORE)
                .add(Blocks.DEEPSLATE_REDSTONE_ORE)
                .add(Blocks.BELL)
                .add(ModRegistry.Blocks.COMPUTER_COMMAND.get())
                .add(ModRegistry.Blocks.COMPUTER_ADVANCED.get())
                .add(ModRegistry.Blocks.COMPUTER_NORMAL.get())
                .add(ModRegistry.Blocks.TURTLE_ADVANCED.get())
                .add(ModRegistry.Blocks.TURTLE_NORMAL.get())
        ;

        getOrCreateTagBuilder(ChallengeTags.BREAKABLE_BLOCKS)
                .addOptionalTag(BlockTags.FLOWERS) // Allow players to decorate! Not much else to do anyways.
                .addOptionalTag(BlockTags.FIRE) // we are not The Sims
        ;

        getOrCreateTagBuilder(ChallengeTags.PLACEABLE_BLOCKS)
                .addOptionalTag(BlockTags.FLOWERS)
        ;

        getOrCreateTagBuilder(ComputerCraftTags.Blocks.COMPUTER)
                .addOptionalTag(BlockTags.DRAGON_IMMUNE)
                .addOptionalTag(BlockTags.WITHER_IMMUNE)
        ;

        getOrCreateTagBuilder(ComputerCraftTags.Blocks.TURTLE)
                .addOptionalTag(BlockTags.DRAGON_IMMUNE)
                .addOptionalTag(BlockTags.WITHER_IMMUNE)
        ;
    }
}
