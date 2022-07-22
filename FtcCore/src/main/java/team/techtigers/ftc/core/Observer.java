package team.techtigers.ftc.core;

public interface Observer {
    public void update(State s) throws StatePropertyNotFoundException;

}
