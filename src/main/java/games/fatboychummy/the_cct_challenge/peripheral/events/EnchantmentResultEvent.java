package games.fatboychummy.the_cct_challenge.peripheral.events;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class EnchantmentResultEvent extends ComputerEvent {
    public static final String EVENT = TheCCTChallenge.id("enchantment_result").toString();
    private final boolean success;
    private final String result;
    private final Integer enchantmentLevel;
    private final UUID uuid;

    public EnchantmentResultEvent(@NotNull UUID uuid, boolean success, @NotNull String result, @Nullable Integer enchantmentLevel) {
        this.uuid = uuid;
        this.success = success;
        this.result = result;
        this.enchantmentLevel = enchantmentLevel;
    }

    public String getEventName() {
        return EVENT;
    }

    @Override
    public Object[] getArgs() {
        return new Object[] {uuid.toString(), success, result, enchantmentLevel};
    }
}
