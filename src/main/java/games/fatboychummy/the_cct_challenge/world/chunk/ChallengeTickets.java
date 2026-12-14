package games.fatboychummy.the_cct_challenge.world.chunk;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ChunkLevel;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.server.level.TicketType;

import java.util.Comparator;
import java.util.UUID;

public class ChallengeTickets {
    private static final Comparator<BlockPos> BLOCK_POS_COMPARATOR =
            Comparator.comparingLong(BlockPos::asLong);

    public static final TicketType<BlockPos> TURTLE_PORTAL_TICKET =
            TicketType.create(
                    "turtle_portal",
                    BLOCK_POS_COMPARATOR,
                    60 * 20 // A full 60 seconds.
            );

    public static final int TURTLE_PORTAL_TICKET_LEVEL = ChunkLevel.byStatus(FullChunkStatus.ENTITY_TICKING);

    public static final TicketType<UUID> TURTLE_TICKET =
            TicketType.<UUID>create(
                    "turtle",
                    Comparator.naturalOrder()
            ); // Turtles keep their own chunk + 3 chunk radius around themselves loaded always.

    public static final int TURTLE_TICKET_LEVEL = ChunkLevel.byStatus(FullChunkStatus.ENTITY_TICKING);
}
