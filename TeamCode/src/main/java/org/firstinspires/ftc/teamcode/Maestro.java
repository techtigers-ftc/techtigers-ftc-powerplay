package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.DropperInstructions;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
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
    private DriveInstructions driveInstructions;
    private DropperInstructions dropperInstructions;
    private IOutput driver;
    private IOutput dropper;

    /**
     * Initialize state
     *
     * @param state The state
     */
    public Maestro(State state) {
        this.state = state;
    }

    private void updateOutput(IOutput output, Object instructions) {
        try {
            output.update(instructions);
        } catch (Exception e) {
            throw new IllegalArgumentException("Output: " + output + "is not initialized");
        }
    }

    /**
     * Generate a set of instructions
     */
    public void process() {
        Instructions baseInstructions = new Instructions();

        try {
            baseInstructions.setValue("drivePowerX", state.getValue(StateKeys.DRIVE_POWER_X));
            baseInstructions.setValue("drivePowerY", state.getValue(StateKeys.DRIVE_POWER_Y));
            baseInstructions.setValue("turnPower", state.getValue(StateKeys.TURN_POWER));

            baseInstructions.setValue("dropperRotation", state.getValue(StateKeys.DROPPER_ROTATION));
            baseInstructions.setValue("dropperExtension", state.getValue(StateKeys.DROPPER_EXTENSION));
            baseInstructions.setValue("dropperClaw", state.getValue(StateKeys.DROPPER_CLAW));
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }

        this.driveInstructions = Translator.getDriveInstructions(baseInstructions);
        this.dropperInstructions = Translator.getDropperInstructions(baseInstructions);

        updateOutput(driver, driveInstructions);
        updateOutput(driver, dropperInstructions);
    }

    public void setDriver(IOutput driver) {
        this.driver = driver;
    }

    public void setDropper(IOutput dropper) {
        this.dropper = dropper;
    }
}