package games.fatboychummy.the_cct_challenge.block.block_entities;

import com.mojang.datafixers.types.Type;
import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.block.ChallengeBlocks;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ChallengeBlockEntityTypes {
    public static final BlockEntityType<MechanizedEnchanterBlockEntity> MECHANIZED_ENCHANTER = register("mechanized_enchanter", BlockEntityType.Builder.of(MechanizedEnchanterBlockEntity::new, ChallengeBlocks.MECHANIZED_ENCHANTER));

    private static <T extends BlockEntity> BlockEntityType<T> register(String string, BlockEntityType.Builder<T> builder) {
        Type<?> type = Util.fetchChoiceType(References.BLOCK_ENTITY, string);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, string, builder.build(type));
    }

    public static void init() {
        TheCCTChallenge.LOGGER.info("REGISTER BLOCK ENTITIES");
    }
}
