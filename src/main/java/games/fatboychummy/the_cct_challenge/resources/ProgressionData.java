package games.fatboychummy.the_cct_challenge.resources;

import net.minecraft.util.RandomSource;

public record ProgressionData(int breakWeight, int weakWeight, int strongWeight, int enchantmentTime, int threshold) {
    public ProgressionData {
        if (breakWeight < 0 || weakWeight < 0 || strongWeight < 0)
            throw new IllegalArgumentException("Weights cannot be negative");

        if (breakWeight + weakWeight + strongWeight <= 0)
            throw new IllegalArgumentException("Total weight must be positive");
    }

    public enum StrengthType {
        BREAK,
        WEAK,
        STRONG;
    }

    public StrengthType roll(RandomSource random) {
        final int totalWeight = breakWeight + weakWeight + strongWeight;
        final int rolled = random.nextInt(0, totalWeight);

        if (rolled < breakWeight)
            return StrengthType.BREAK;

        if (rolled < breakWeight + weakWeight)
            return StrengthType.WEAK;

        return StrengthType.STRONG;
    }
}
