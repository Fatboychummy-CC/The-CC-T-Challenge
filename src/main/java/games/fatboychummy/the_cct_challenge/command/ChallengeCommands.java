package games.fatboychummy.the_cct_challenge.command;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.command.impl.ChallengeAutonomousCommand;
import games.fatboychummy.the_cct_challenge.command.impl.ChallengeHelpCommand;
import games.fatboychummy.the_cct_challenge.command.impl.ChallengeToggleBypassCommand;
import games.fatboychummy.the_cct_challenge.command.impl.IBaseCommand;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;

public class ChallengeCommands {
    private static final IBaseCommand HELP = new ChallengeHelpCommand();
    private static final IBaseCommand TOGGLE_BYPASS = new ChallengeToggleBypassCommand();
    private static final IBaseCommand SET_AUTONOMOUS = new ChallengeAutonomousCommand();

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
                            .then(Commands.literal("autonomous")
                                    .executes(SET_AUTONOMOUS::execute)
                            )
            );
        }));

        ChallengeAutonomousCommand.init();
    }
}
