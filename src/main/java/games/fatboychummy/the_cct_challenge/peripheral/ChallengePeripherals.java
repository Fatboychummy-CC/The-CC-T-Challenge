package games.fatboychummy.the_cct_challenge.peripheral;

import dan200.computercraft.api.peripheral.PeripheralLookup;
import games.fatboychummy.the_cct_challenge.block.block_entities.ChallengeBlockEntityTypes;
import games.fatboychummy.the_cct_challenge.block.block_entities.MechanizedEnchanterBlockEntity;
import games.fatboychummy.the_cct_challenge.peripheral.enchantment.MechanizedEnchanterPeripheral;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.EnchantmentTableBlockEntity;

public class ChallengePeripherals {
    public static void init() {
        PeripheralLookup.get().registerForBlockEntities(
                (blockEntity, context) -> ((MechanizedEnchanterBlockEntity) blockEntity).getPeripheral(),
                ChallengeBlockEntityTypes.MECHANIZED_ENCHANTER
        );
    }
}
