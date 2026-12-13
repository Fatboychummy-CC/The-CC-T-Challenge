package games.fatboychummy.the_cct_challenge.mixin;

import com.mojang.brigadier.context.CommandContext;
import games.fatboychummy.the_cct_challenge.gamerules.ChallengeGameRules;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.commands.GameRuleCommand;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRuleCommand.class)
public class GameRuleLocker {
    @Inject(
            method = "setRule",
            at = @At("HEAD"),
            cancellable = true
    )
    private static <T extends GameRules.Value<T>> void onSetRule(
            CommandContext<CommandSourceStack> context,
            GameRules.Key<T> key,
            CallbackInfoReturnable<Integer> cir
    ) {
        CommandSourceStack stack = context.getSource();
        MinecraftServer server = stack.getServer();

        if (
                server.getGameRules().getBoolean(ChallengeGameRules.LOCK_CHALLENGE_RULES) &&
                        ChallengeGameRules.isChallengeGameRule(key)
        ) {
            stack.sendFailure(Component.translatable("commands.gamerule.locked", key.getId()));
            cir.setReturnValue(0);
            return;
        }
    }
}
