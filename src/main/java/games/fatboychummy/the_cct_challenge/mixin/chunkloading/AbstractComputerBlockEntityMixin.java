package games.fatboychummy.the_cct_challenge.mixin.chunkloading;

import dan200.computercraft.shared.computer.blocks.AbstractComputerBlockEntity;
import dan200.computercraft.shared.turtle.blocks.TurtleBlockEntity;
import dan200.computercraft.shared.turtle.core.TurtleBrain;
import games.fatboychummy.the_cct_challenge.world.chunk.IChunkWipable;
import games.fatboychummy.the_cct_challenge.world.chunk.ITurtleMovement;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// I want to never touch mixins again, after having to deal with whatever the fuck this is
// See TurtleBlockEntityMixin.

@Mixin(AbstractComputerBlockEntity.class)
public class AbstractComputerBlockEntityMixin {
    @Inject(
            at = @At("TAIL"),
            method = "setRemoved"
    )
    private void onRemove(CallbackInfo ci) {
        if ((Object) this instanceof TurtleBlockEntity turtle) {
            if (!(turtle.getLevel() instanceof ServerLevel))
                return; // Ignore client

            if (turtle instanceof ITurtleMovement turtleMovement)
                if (turtleMovement.the_cct_challenge$isMoving())
                    return; // If the turtle is moving, it triggers setRemoved.


            TurtleBrain brain = ((TurtleBlockEntityAccessorMixin) turtle)
                    .the_cct_challenge$getBrain();

            if ((Object) brain instanceof IChunkWipable turtleBrain)
                turtleBrain.the_cct_challenge$wipeChunks(); // LE WIPE
        }
    }
}
