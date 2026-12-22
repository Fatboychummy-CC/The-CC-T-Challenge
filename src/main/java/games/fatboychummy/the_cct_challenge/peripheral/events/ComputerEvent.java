package games.fatboychummy.the_cct_challenge.peripheral.events;

public abstract class ComputerEvent {
    public abstract String getEventName();
    public abstract Object[] getArgs(); // including the event name!
}
