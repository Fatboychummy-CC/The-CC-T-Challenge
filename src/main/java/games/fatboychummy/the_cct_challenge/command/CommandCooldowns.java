package games.fatboychummy.the_cct_challenge.command;

import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CommandCooldowns {
    private static final Map<String, Map<Player, Long>> cooldowns = new HashMap<>();

    public static void registerCommand(String commandName) {
        cooldowns.put(commandName, new HashMap<>());
    }



    public static void setCooldown(String command, Player player, long ticks) {
        if (player.getServer() == null) {
            return;
        }

        cooldowns.get(command).put(player, (long) player.getServer().getTickCount() + ticks);
    }



    public static boolean isOnCooldown(String command, Player player) {
        if (player.getServer() == null) {
            return false;
        }

        Map<Player, Long> players = cooldowns.get(command);
        Long expiry = players.get(player);

        if (expiry == null) {
            return false;
        }

        long currentTick = player.getServer().getTickCount();
        if (currentTick >= expiry) {
            players.remove(player);
            return false;
        }

        return true;
    }
}
