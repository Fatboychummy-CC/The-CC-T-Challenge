package games.fatboychummy.the_cct_challenge.command.impl;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;

public interface IBaseCommand {
    int execute(CommandContext<CommandSourceStack> command) throws CommandSyntaxException;
}
