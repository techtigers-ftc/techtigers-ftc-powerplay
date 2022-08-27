package team.techtigers.ftc.core;

import java.util.ArrayList;

/**
 * This is the Subject class, which Observers will learn their tasks from
 */
public abstract class Subject {
    public State state;
    public Instruction[] instructions;

    /**
     * Initialize State
     * @param state the state
     */
    public Subject(State state){
        this.state = state;
    }

    ArrayList<Observer> observers = new ArrayList<>();
    public void attach(Observer o) {
        observers.add(o);
    }
    public void detach(Observer o) {
        observers.remove(o);
    }

    /**
     * Generates a set of instructions given state
     * @return The set of instructions
     */
    public abstract Instruction[] parseState();

    /**
     * Sends instructions to all the Subject's observers
     * @throws StatePropertyNotFoundException
     */
    public void notifyObservers() throws StatePropertyNotFoundException {
        for (Instruction i:instructions) {
            i.target.update(i);
        }
    }
}
