package games.fatboychummy.the_cct_challenge.peripheral.events;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;

public class EnchanterLevelUpEvent extends ComputerEvent {
    public static final String EVENT = TheCCTChallenge.id("enchanter_level_up").toString();
    private final int newLevel;

    public EnchanterLevelUpEvent(int newLevel) {
        this.newLevel = newLevel;
    }

    @Override
    public String getEventName() {
        return EVENT;
    }

    @Override
    public Object[] getArgs() {
        return new Object[] {newLevel};
    }
}
