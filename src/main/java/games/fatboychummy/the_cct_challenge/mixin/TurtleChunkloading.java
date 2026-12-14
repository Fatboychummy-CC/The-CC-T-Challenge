package games.fatboychummy.the_cct_challenge.mixin;

import dan200.computercraft.shared.turtle.core.TurtleBrain;
import games.fatboychummy.the_cct_challenge.gamerules.ChallengeGameRules;
import games.fatboychummy.the_cct_challenge.world.chunk.ChallengeTickets;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.*;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(TurtleBrain.class)
public class TurtleChunkloading {
    @Unique
    private ChunkPos the_cct_challenge$loadedChunk = new ChunkPos(0, 0);

    @Unique ServerLevel the_cct_challenge$loadedLevel;

    @Unique
    private final UUID the_cct_challenge$ticketRef = UUID.randomUUID();

    @Unique
    private void the_cct_challenge$wipeChunks(int radius, ServerLevel level, ChunkPos pos) {
        ServerChunkCache chunks = level.getChunkSource();

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                ChunkPos chunk = new ChunkPos(pos.x + x, pos.z + z);

                chunks.removeRegionTicket(
                        ChallengeTickets.TURTLE_TICKET,
                        chunk,
                        ChallengeTickets.TURTLE_TICKET_LEVEL,
                        the_cct_challenge$ticketRef
                );
            }
        }
    }

    @Unique
    private void the_cct_challenge$removeExtraChunks(
            int radius,
            ServerLevel level,
            ChunkPos from,
            ChunkPos to
    ) {
        ServerChunkCache chunks = level.getChunkSource();

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                ChunkPos oldChunk = new ChunkPos(from.x + x, from.z + z);

                // Checks if this chunk is in the new radius.
                if (Math.abs(oldChunk.x - to.x) <= radius &&
                        Math.abs(oldChunk.z - to.z) <= radius) {
                    continue;
                }

                chunks.removeRegionTicket(
                        ChallengeTickets.TURTLE_TICKET,
                        oldChunk,
                        ChallengeTickets.TURTLE_TICKET_LEVEL,
                        the_cct_challenge$ticketRef
                );
            }
        }
    }

    @Unique
    private void the_cct_challenge$addChunks(int radius, ServerLevel level, ChunkPos pos) {
        ServerChunkCache chunks = level.getChunkSource();

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                ChunkPos chunk = new ChunkPos(pos.x + x, pos.z + z);

                chunks.addRegionTicket(
                        ChallengeTickets.TURTLE_TICKET,
                        chunk,
                        ChallengeTickets.TURTLE_TICKET_LEVEL,
                        the_cct_challenge$ticketRef
                );
            }
        }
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
                the_cct_challenge$wipeChunks(radius, the_cct_challenge$loadedLevel, the_cct_challenge$loadedChunk);
            }

            the_cct_challenge$addChunks(radius, level, newLoadedChunk);
            the_cct_challenge$loadedLevel = level;
            the_cct_challenge$loadedChunk = newLoadedChunk;
            return;
        }


        if (!newLoadedChunk.equals(the_cct_challenge$loadedChunk)) {
            the_cct_challenge$removeExtraChunks(radius, level, the_cct_challenge$loadedChunk, newLoadedChunk);
            the_cct_challenge$addChunks(radius, level, newLoadedChunk);

            the_cct_challenge$loadedChunk = newLoadedChunk;
        }
    }
}
