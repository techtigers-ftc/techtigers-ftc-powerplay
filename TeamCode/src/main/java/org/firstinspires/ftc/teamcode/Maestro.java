package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import java.util.HashMap;

import team.techtigers.ftc.core.Instructions;
import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * This is the Maestro, which gives tasks to the Outputs
 */
public class Maestro {
    public State state;
    public IOutput[] outputs;
    private DriveInstructions driveInstructions;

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
     */
    public void parseState() throws StatePropertyNotFoundException {
        Instructions baseInstructions = new Instructions();

        try {
            baseInstructions.setValue("drivePowerX", state.getValue(StateKeys.DRIVE_POWER_X));
            baseInstructions.setValue("drivePowerY", state.getValue(StateKeys.DRIVE_POWER_Y));
            baseInstructions.setValue("turnPower", state.getValue(StateKeys.TURN_POWER));
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }

        this.driveInstructions = Translator.getDriveInstructions(baseInstructions);

        updateOutputs();
    }

    /**
     * Sends instructions to all the outputs
     * @throws StatePropertyNotFoundException Is thown when an Instruction property is not found
     */
    public void updateOutputs() throws StatePropertyNotFoundException { // add throws InstructionPropertyNotFoundException
        outputs[0].update(driveInstructions);
    }
}