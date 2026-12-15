package games.fatboychummy.the_cct_challenge.gamerules;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;

import java.util.HashSet;
import java.util.Set;

public class ChallengeGameRules {
    public static final String AUTONOMOUS_MODE_ID = "autonomousMode";
    public static final String TURTLE_NETHER_PORTAL_COST_ID = "turtleNetherPortalCost";
    public static final String TURTLE_END_PORTAL_COST_ID = "turtleEndPortalCost";
    public static final String LOCK_CHALLENGE_RULES_ID = "lockChallengeRules";
    public static final String TURTLE_CHUNKLOAD_RADIUS_ID = "turtleChunkloadRadius";
    public static final String STARTER_ITEMS_ID = "giveStarterItems";
    public static final String SWORD_DURABILITY_ID = "starterSwordDurability";
    private static final Set<String> RULE_SET = new HashSet<>();

    public static void init() {
        RULE_SET.add(AUTONOMOUS_MODE_ID);
        RULE_SET.add(TURTLE_NETHER_PORTAL_COST_ID);
        RULE_SET.add(TURTLE_END_PORTAL_COST_ID);
        RULE_SET.add(LOCK_CHALLENGE_RULES_ID);
        RULE_SET.add(TURTLE_CHUNKLOAD_RADIUS_ID);
        RULE_SET.add(STARTER_ITEMS_ID);
        RULE_SET.add(SWORD_DURABILITY_ID);
    }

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
    public static final GameRules.Key<GameRules.BooleanValue> LOCK_CHALLENGE_RULES =
            GameRuleRegistry.register(
                    LOCK_CHALLENGE_RULES_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createBooleanRule(true)
            );

    public static final GameRules.Key<GameRules.IntegerValue> TURTLE_CHUNKLOAD_RADIUS =
            GameRuleRegistry.register(
                    TURTLE_CHUNKLOAD_RADIUS_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(2, 2, 4)
            );

    public static final GameRules.Key<GameRules.BooleanValue> STARTER_ITEMS =
            GameRuleRegistry.register(
                    STARTER_ITEMS_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createBooleanRule(true)
            );

    public static final GameRules.Key<GameRules.IntegerValue> SWORD_DURABILITY =
            GameRuleRegistry.register(
                    SWORD_DURABILITY_ID,
                    ChallengeGameRuleCategories.CHALLENGE,
                    GameRuleFactory.createIntRule(2, 1, Items.IRON_SWORD.getMaxDamage())
            );

    public static boolean isChallengeGameRule(GameRules.Key<?> key) {
        return RULE_SET.contains(key.getId());
    }
}
