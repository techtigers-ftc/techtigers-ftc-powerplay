package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;

import team.techtigers.ftc.core.Instruction;
import team.techtigers.ftc.core.Observer;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.Subject;

/**
 * This is the Commander, which gives tasks to its observers
 */
public class Maestro extends Subject {
    public State state;

    /**
     * Initialize state
     * @param state The state
     */
    public Maestro(State state){
        super(state);
    }

    /**
     * Generate a set of instructions
     * @return the instructions
     */
    @Override
    public Instruction[] parseState() {
        return new Instruction[10];

    }

    /**
     * Initialize the list of observers
     */
    ArrayList<Observer> observers = new ArrayList<>();

}