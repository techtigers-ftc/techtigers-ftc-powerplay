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

    ArrayList<Output> observers = new ArrayList<>();
    public void attach(Output o) {
        observers.add(o);
    }
    public void detach(Output o) {
        observers.remove(o);
    }

    /**
     * Generates a set of instructions given state
     * @return The set of instructions
     */
    public Instruction[] parseState() {
        return new Instruction[0];
    };

    /**
     * Sends instructions to all the Subject's observers
     * @throws StatePropertyNotFoundException
     */
    public void notifyObservers() throws StatePropertyNotFoundException { // add throws InstructionPropertyNotFoundException
        for (Instruction i:instructions) {
            i.target.update(i);
        }
    }
}
