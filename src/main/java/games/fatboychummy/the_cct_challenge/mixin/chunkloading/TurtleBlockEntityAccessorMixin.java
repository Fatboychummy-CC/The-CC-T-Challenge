package games.fatboychummy.the_cct_challenge.mixin.chunkloading;

import dan200.computercraft.api.peripheral.IPeripheral;
import dan200.computercraft.shared.turtle.blocks.TurtleBlockEntity;
import dan200.computercraft.shared.turtle.core.TurtleBrain;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TurtleBlockEntity.class)
public interface TurtleBlockEntityAccessorMixin {
    @Accessor("brain")
    TurtleBrain the_cct_challenge$getBrain();
}
