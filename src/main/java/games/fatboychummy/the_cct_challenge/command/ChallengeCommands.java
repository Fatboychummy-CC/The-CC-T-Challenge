package games.fatboychummy.the_cct_challenge.command;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.command.impl.ChallengeHelpCommand;
import games.fatboychummy.the_cct_challenge.command.impl.ChallengeToggleBypassCommand;
import games.fatboychummy.the_cct_challenge.command.impl.IBaseCommand;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;

public class ChallengeCommands {
    private static final IBaseCommand HELP = new ChallengeHelpCommand();
    private static final IBaseCommand TOGGLE_BYPASS = new ChallengeToggleBypassCommand();

    public static void init() {
        TheCCTChallenge.LOGGER.info("init commands");

        CommandRegistrationCallback.EVENT.register(((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("cctchallenge")
                            .executes(HELP::execute)
                            .then(Commands.literal("bypassRestrictions")
                                    .requires(source -> source.hasPermission(4))
                                    .executes(TOGGLE_BYPASS::execute)
                            )
            );
        }));
    }
}
