package games.fatboychummy.the_cct_challenge.world.data;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public class ChallengeWorldData extends SavedData {
    private boolean starterTurtleSpawned = false;

    public static ChallengeWorldData load(CompoundTag compoundTag) {
        ChallengeWorldData data = new ChallengeWorldData();
        data.starterTurtleSpawned = compoundTag.getBoolean("StarterTurtleSpawned");
        return data;
    }

    @Override
    public @NotNull CompoundTag save(CompoundTag compoundTag) {
        compoundTag.putBoolean("StarterTurtleSpawned", starterTurtleSpawned);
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
    }
}
