package games.fatboychummy.the_cct_challenge.gamerules;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.level.GameRules;

public class ChallengeGameRules {
    public static final String AUTONOMOUS_MODE_ID = "autonomousMode";
    public static final String TURTLE_NETHER_PORTAL_COST_ID = "turtleNetherPortalCost";
    public static final String TURTLE_END_PORTAL_COST_ID = "turtleEndPortalCost";
    public static final String BASIC_TURTLE_FUEL_LIMIT_ID = "basicTurtleFuel";
    public static final String ADVANCED_TURTLE_FUEL_LIMIT_ID = "advancedTurtleFuel";
    public static final String LOCK_CHALLENGE_RULES_ID = "lockChallengeRules";

    public static final GameRules.Key<GameRules.BooleanValue> AUTONOMOUS_MODE =
            GameRuleRegistry.register(
                    AUTONOMOUS_MODE_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createBooleanRule(false)
            );

    public static final GameRules.Key<GameRules.IntegerValue> TURTLE_NETHER_PORTAL_COST =
            GameRuleRegistry.register(
                    TURTLE_NETHER_PORTAL_COST_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(10_000, 1, 5_000_000)
            );
    public static final GameRules.Key<GameRules.IntegerValue> TURTLE_END_PORTAL_COST =
            GameRuleRegistry.register(
                    TURTLE_END_PORTAL_COST_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(100_000, 1, 5_000_000)
            );
    public static final GameRules.Key<GameRules.IntegerValue> BASIC_TURTLE_FUEL =
            GameRuleRegistry.register(
                    BASIC_TURTLE_FUEL_LIMIT_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(7_500, 1, 10_000_000)
            );
    public static final GameRules.Key<GameRules.IntegerValue> ADVANCED_TURTLE_FUEL =
            GameRuleRegistry.register(
                    ADVANCED_TURTLE_FUEL_LIMIT_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(200_000, 1, 10_000_000)
            );
    public static final GameRules.Key<GameRules.BooleanValue> LOCK_CHALLENGE_RULES =
            GameRuleRegistry.register(
                LOCK_CHALLENGE_RULES_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createBooleanRule(true)
            );

    public static void init() {
        // Nothing?
    }
}
