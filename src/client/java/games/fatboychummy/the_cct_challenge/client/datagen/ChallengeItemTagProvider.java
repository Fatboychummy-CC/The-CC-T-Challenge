package games.fatboychummy.the_cct_challenge.client.datagen;

import dan200.computercraft.api.ComputerCraftTags;
import dan200.computercraft.shared.ModRegistry;
import games.fatboychummy.the_cct_challenge.world.ChallengeTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ChallengeItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ChallengeItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        // These are probably redundant, but I can't find an item tag for armor.
        // Thus, I'm creating a tag for every piece of enchantable equipment.
        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_AXES)
                .addOptionalTag(ItemTags.AXES);
        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_PICKAXES)
                .addOptionalTag(ItemTags.PICKAXES);
        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_HOES)
                .addOptionalTag(ItemTags.HOES);
        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_SHOVELS)
                .addOptionalTag(ItemTags.SHOVELS);
        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_SWORDS)
                .addOptionalTag(ItemTags.SWORDS);

        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_BOWS)
                .add(Items.CROSSBOW);

        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_HELMETS)
                .add(Items.LEATHER_HELMET)
                .add(Items.CHAINMAIL_HELMET)
                .add(Items.IRON_HELMET)
                .add(Items.GOLDEN_HELMET)
                .add(Items.TURTLE_HELMET)
                .add(Items.DIAMOND_HELMET)
                .add(Items.NETHERITE_HELMET);

        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_CHESTPLATES)
                .add(Items.LEATHER_CHESTPLATE)
                .add(Items.CHAINMAIL_CHESTPLATE)
                .add(Items.IRON_CHESTPLATE)
                .add(Items.GOLDEN_CHESTPLATE)
                .add(Items.DIAMOND_CHESTPLATE)
                .add(Items.NETHERITE_CHESTPLATE);

        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_LEGGINGS)
                .add(Items.LEATHER_LEGGINGS)
                .add(Items.CHAINMAIL_LEGGINGS)
                .add(Items.IRON_LEGGINGS)
                .add(Items.GOLDEN_LEGGINGS)
                .add(Items.DIAMOND_LEGGINGS)
                .add(Items.NETHERITE_LEGGINGS);

        getOrCreateTagBuilder(ChallengeTags.ENCHANTABLE_BOOTS)
                .add(Items.LEATHER_BOOTS)
                .add(Items.CHAINMAIL_BOOTS)
                .add(Items.IRON_BOOTS)
                .add(Items.GOLDEN_BOOTS)
                .add(Items.DIAMOND_BOOTS)
                .add(Items.NETHERITE_BOOTS);

    }
}
