package games.fatboychummy.the_cct_challenge.mixin.chunkloading;

import dan200.computercraft.shared.turtle.blocks.TurtleBlockEntity;
import games.fatboychummy.the_cct_challenge.world.chunk.ITurtleMovement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.lang.reflect.Field;

@Mixin(TurtleBlockEntity.class)
public abstract class TurtleBlockEntityMixin implements ITurtleMovement {
    @Unique
    private static final Field MOVE_STATE;

    static {
        try {
            MOVE_STATE = TurtleBlockEntity.class.getDeclaredField("moveState");
            MOVE_STATE.setAccessible(true);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    @Unique
    public boolean the_cct_challenge$isMoving() {
        // I swear to god doing anything more advanced with CC than just adding a peripheral becomes such a fucking pain
        try {
            Object state = MOVE_STATE.get(this);
            return state.toString().equals("IN_PROGRESS") || state.toString().equals("MOVED");
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
