package org.firstinspires.ftc.teamcode;

import team.techtigers.ftc.core.Instructions;
import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * This is the Maestro, which gives tasks to the observers which are attached to it
 */
public class Maestro {
    public State state;
    public IOutput[] outputs;

    /**
     * Initialize state
     * @param state The state
     */
    public Maestro(State state, IOutput[] outputs){
        this.state = state;
        this.outputs = outputs;
    }

    /**
     * Generate a set of instructions
     * @return the instructions
     */
    public Instructions[] parseState() {
        return new Instructions[10];
    }

    /**
     * Sends instructions to all the outputs
     * @throws StatePropertyNotFoundException
     */
    public void notifyObservers() throws StatePropertyNotFoundException { // add throws InstructionPropertyNotFoundException
        for (IOutput o: outputs) {
//            do translator + getting instructions here.
        }
    }
}