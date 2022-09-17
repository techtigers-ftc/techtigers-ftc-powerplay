package org.firstinspires.ftc.teamcode;

import team.techtigers.ftc.core.Instruction;
import team.techtigers.ftc.core.Output;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * This is the Commander, which gives tasks to the observers which are attached to it
 */
public class Maestro {
    public State state;
    public Output[] outputs;

    /**
     * Initialize state
     * @param state The state
     */
    public Maestro(State state){
        this.state = state;
    }

    /**
     * Generate a set of instructions
     * @return the instructions
     */
    public Instruction[] parseState() {
        return new Instruction[10];
    }

    /**
     * Sends instructions to all the outputs
     * @throws StatePropertyNotFoundException
     */
    public void notifyObservers() throws StatePropertyNotFoundException { // add throws InstructionPropertyNotFoundException
        for (Output o: outputs) {
//            do translator + getting instructions here.
        }
    }
}