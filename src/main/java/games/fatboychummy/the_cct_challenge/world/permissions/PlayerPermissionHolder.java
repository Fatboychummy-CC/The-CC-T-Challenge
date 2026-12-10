package games.fatboychummy.the_cct_challenge.world.permissions;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class PlayerPermissionHolder {
    private static final Map<Player, PlayerPermissions> permissions = new HashMap<>();

    // TODO: This data needs to be saved!

    public static void registerPlayer(Player player) {
        if (permissions.containsKey(player)) return;

        permissions.put(player, new PlayerPermissions());
    }



    /**
     * Really, should never be null, but could be during initialization or something?
     * @param player The player to grab perms for.
     * @return The permission object.
     */
    public static @Nullable PlayerPermissions getPermissions(Player player) {
        return permissions.get(player);
    }
}
