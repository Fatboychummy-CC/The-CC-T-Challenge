package games.fatboychummy.the_cct_challenge.world.data;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class ChallengeWorldData extends SavedData {
    private boolean starterTurtleSpawned = false;
    private final Set<UUID> playersGivenSpawnItems = new HashSet<>();

    public boolean hasReceivedSpawnItems(UUID player) {
        return playersGivenSpawnItems.contains(player);
    }

    public void markSpawnItemsGiven(UUID player) {
        playersGivenSpawnItems.add(player);
        setDirty();
    }


    public static ChallengeWorldData load(CompoundTag compoundTag) {
        TheCCTChallenge.LOGGER.info("Loading challenge data...");
        ChallengeWorldData data = new ChallengeWorldData();

        data.starterTurtleSpawned = compoundTag.getBoolean("StarterTurtleSpawned");
        TheCCTChallenge.LOGGER.info("Got 'StarterTurtleSpawned' as {}", data.starterTurtleSpawned);

        ListTag players = compoundTag.getList(
                "PlayersGivenSpawnItems",
                ListTag.TAG_COMPOUND
        );
        TheCCTChallenge.LOGGER.info("Players:");
        for (int i = 0; i < players.size(); i++) {
            CompoundTag playerTag = players.getCompound(i);
            UUID uuid = playerTag.getUUID("UUID");
            data.playersGivenSpawnItems.add(uuid);
            TheCCTChallenge.LOGGER.info("- Got 'UUID' as {}", uuid);
        }

        TheCCTChallenge.LOGGER.info("Done.");

        return data;
    }

    @Override
    public @NotNull CompoundTag save(CompoundTag compoundTag) {
        TheCCTChallenge.LOGGER.info("Saving challenge world data...");
        compoundTag.putBoolean("StarterTurtleSpawned", starterTurtleSpawned);
        TheCCTChallenge.LOGGER.info("Put 'StarterTurtleSpawned' as {}", starterTurtleSpawned);

        ListTag players = new ListTag();

        TheCCTChallenge.LOGGER.info("Players:");
        for (UUID uuid : playersGivenSpawnItems) {
            CompoundTag playerTag = new CompoundTag();
            playerTag.putUUID("UUID", uuid);
            TheCCTChallenge.LOGGER.info("- Put 'UUID' as {}", uuid);
            players.add(playerTag);
        }

        compoundTag.put("PlayersGivenSpawnItems", players);
        TheCCTChallenge.LOGGER.info("Put 'PlayersGivenSpawnItems' as {}", players);

        return compoundTag;
    }

    public boolean hasStarterTurtleSpawned() {
        return starterTurtleSpawned;
    }

    public static ChallengeWorldData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                ChallengeWorldData::load,
                ChallengeWorldData::new,
                TheCCTChallenge.MOD_ID
        );
    }

    public void setStarterTurtleSpawned() {
        starterTurtleSpawned = true;
        setDirty();
    }
}
