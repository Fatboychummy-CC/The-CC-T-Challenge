package games.fatboychummy.the_cct_challenge.mixin.chunkloading;

import dan200.computercraft.shared.turtle.core.TurtleBrain;
import games.fatboychummy.the_cct_challenge.gamerules.ChallengeGameRules;
import games.fatboychummy.the_cct_challenge.world.chunk.ChallengeTickets;
import games.fatboychummy.the_cct_challenge.world.chunk.IChunkWipable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.*;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(TurtleBrain.class)
public abstract class TurtleBrainMixin implements IChunkWipable {
    @Unique
    private ChunkPos the_cct_challenge$loadedChunk = new ChunkPos(0, 0);

    @Unique
    @Nullable
    private ServerLevel the_cct_challenge$loadedLevel = null;

    @Unique
    private int the_cct_challenge$loadedRadius = 0;

    @Unique
    private final UUID the_cct_challenge$ticketRef = UUID.randomUUID();

    @Unique
    public void the_cct_challenge$wipeChunks() {
        if (the_cct_challenge$loadedLevel == null)
            return; // No-op.&

        the_cct_challenge$loadedLevel.getChunkSource().removeRegionTicket(
                ChallengeTickets.TURTLE_TICKET,
                the_cct_challenge$loadedChunk,
                the_cct_challenge$loadedRadius,
                the_cct_challenge$ticketRef
        );
    }

    @Unique
    private void the_cct_challenge$removeChunks(
            int radius,
            ServerLevel level,
            ChunkPos from
    ) {
        level.getChunkSource().removeRegionTicket(
                ChallengeTickets.TURTLE_TICKET,
                from,
                radius,
                the_cct_challenge$ticketRef
        );
    }

    @Unique
    private void the_cct_challenge$addChunks(int radius, ServerLevel level, ChunkPos pos) {
        level.getChunkSource().addRegionTicket(
                ChallengeTickets.TURTLE_TICKET,
                pos,
                radius,
                the_cct_challenge$ticketRef
        );
    }

    @Inject(
            at = @At("RETURN"),
            method = "teleportTo"
    )
    private void setChunkLoaded(Level world, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue())
            return;

        // Movement is not allowed on the client, it's the very first thing teleportTo checks for.
        // This is a safe operation.
        ServerLevel level = (ServerLevel) world;

        // Todo: We need to hook into changes in this value so we can remove old chunks!
        int radius = level.getServer().getGameRules().getInt(ChallengeGameRules.TURTLE_CHUNKLOAD_RADIUS);

        // If we make it here, movement is successful.
        ChunkPos newLoadedChunk = new ChunkPos(pos);

        if (the_cct_challenge$loadedLevel != level) {
            // The turtle is teleporting between dimensions!

            if (the_cct_challenge$loadedLevel != null) {
                // The turtle is actually teleporting between dimensions (loadedLevel will be null on startup)
                the_cct_challenge$wipeChunks();
            }

            the_cct_challenge$addChunks(radius, level, newLoadedChunk);
            the_cct_challenge$loadedLevel = level;
            the_cct_challenge$loadedChunk = newLoadedChunk;
            the_cct_challenge$loadedRadius = radius;
            return;
        }


        if (!newLoadedChunk.equals(the_cct_challenge$loadedChunk)) {
            the_cct_challenge$removeChunks(radius, level, the_cct_challenge$loadedChunk);
            the_cct_challenge$addChunks(radius, level, newLoadedChunk);

            the_cct_challenge$loadedChunk = newLoadedChunk;
            the_cct_challenge$loadedRadius = radius;
        }
    }
}
