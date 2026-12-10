package games.fatboychummy.the_cct_challenge.command.impl;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissionHolder;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ChallengeToggleBypassCommand implements IBaseCommand {
    @Override
    public int execute(CommandContext<CommandSourceStack> command) throws CommandSyntaxException {
        CommandSourceStack source = command.getSource();
        Player player = source.getPlayer();
        PlayerPermissions perms = PlayerPermissionHolder.getPermissions(player);
        if (perms == null) {
            source.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
            return 0;
        }

        perms.setBypassing(!perms.playerIsBypassing());
        source.sendSystemMessage(perms.playerIsBypassing() ?
                Component.translatable("message.the_cct_challenge.bypassing") :
                Component.translatable("message.the_cct_challenge.not_bypassing"));

        return Command.SINGLE_SUCCESS;
    }
}
