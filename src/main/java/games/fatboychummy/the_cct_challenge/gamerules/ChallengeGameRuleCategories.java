package games.fatboychummy.the_cct_challenge.gamerules;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.fabricmc.fabric.api.gamerule.v1.CustomGameRuleCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ChallengeGameRuleCategories {
    public static final CustomGameRuleCategory CHALLENGE =
            new CustomGameRuleCategory(
                    new ResourceLocation(TheCCTChallenge.MOD_ID, "challenge"),
                    Component.translatable("customGameRuleCategory.the_cct_challenge")
                            .withStyle(ChatFormatting.RED, ChatFormatting.BOLD) // haha, we stand out now
                                                                                // thank you, IntelliJ, for telling me I needed a comma after laughing in a comment, btw
            );
}
