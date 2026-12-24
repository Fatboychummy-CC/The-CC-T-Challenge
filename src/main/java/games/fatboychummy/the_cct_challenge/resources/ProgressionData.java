package games.fatboychummy.the_cct_challenge.resources;

import net.minecraft.util.RandomSource;

public record ProgressionData(int breakWeight, int failWeight, int weakWeight, int strongWeight, int enchantmentTime, int threshold) {
    public ProgressionData {
        if (breakWeight < 0 || failWeight < 0 || weakWeight < 0 || strongWeight < 0)
            throw new IllegalArgumentException("Weights cannot be negative");
    }

    public enum StrengthType {
        BREAK,
        FAIL,
        WEAK,
        STRONG;
    }

    public StrengthType roll(RandomSource random) {
        final int totalWeight = breakWeight + failWeight + weakWeight + strongWeight;
        final int rolled = random.nextInt(0, totalWeight);

        if (rolled < breakWeight)
            return StrengthType.BREAK;

        if (rolled < breakWeight + failWeight)
            return StrengthType.FAIL;

        if (rolled < breakWeight + failWeight + weakWeight)
            return StrengthType.WEAK;

        return StrengthType.STRONG;
    }
}
