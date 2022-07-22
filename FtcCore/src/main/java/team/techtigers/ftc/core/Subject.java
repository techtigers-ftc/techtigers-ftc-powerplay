package team.techtigers.ftc.core;

import java.util.ArrayList;

public abstract class Subject {
    public State state;

    public Subject(State state){
        this.state = state;
    }
    public void updateState(State state) {
        this.state = state;
    }

    ArrayList<Observer> observers = new ArrayList<>();
    public void attach(Observer o) {
        observers.add(o);
    }
    public void detach(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers() throws StatePropertyNotFoundException {
        for (Observer o:observers) {
            o.update(this.state);
        }
    }
}
