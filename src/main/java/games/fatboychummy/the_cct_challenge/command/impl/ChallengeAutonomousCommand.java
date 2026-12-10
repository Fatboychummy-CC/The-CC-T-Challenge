package games.fatboychummy.the_cct_challenge.command.impl;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import games.fatboychummy.the_cct_challenge.command.CommandCooldowns;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissionHolder;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class ChallengeAutonomousCommand implements IBaseCommand {
    private static final String COMMAND = "autonomous";
    public static void init() {
        CommandCooldowns.registerCommand(COMMAND);
    }

    @Override
    public int execute(CommandContext<CommandSourceStack> command) throws CommandSyntaxException {
        CommandSourceStack stack = command.getSource();
        Player player = stack.getPlayer();

        if (player == null || player.getServer() == null)
            return 0;

        PlayerPermissions permissions = PlayerPermissionHolder.getPermissions(player);
        if (permissions == null) {
            stack.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
            return 0;
        }

        if (permissions.isLevel2()) {
            stack.sendSystemMessage(Component.translatable("message.the_cct_challenge.already_autonomous"));
            return 0;
        }

        if (CommandCooldowns.isOnCooldown(COMMAND, player)) {
            // Upgrade to autonomous.
            permissions.markLevel2();
            stack.sendSystemMessage(Component.translatable("message.the_cct_challenge.autonomous_confirmed"));
            return Command.SINGLE_SUCCESS;
        }

        stack.sendSystemMessage(Component.translatable("message.the_cct_challenge.autonomous_confirmation"));
        CommandCooldowns.setCooldown(COMMAND, player, 5 * 20);
        return Command.SINGLE_SUCCESS;
    }
}
