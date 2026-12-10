package games.fatboychummy.the_cct_challenge.command.impl;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class ChallengeHelpCommand implements IBaseCommand {
    @Override
    public int execute(CommandContext<CommandSourceStack> command) throws CommandSyntaxException {
        command.getSource().sendSystemMessage(Component.translatable("message.the_cct_challenge.help"));
        return Command.SINGLE_SUCCESS;
    }
}
