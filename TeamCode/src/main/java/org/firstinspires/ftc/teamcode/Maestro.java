package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.subprocesses.SlidesCalculator;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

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
    private SlidesCalculator slidesCalculator;
    private IOutput driver;
    private IOutput slidesManipulator;
    private DriveInstructions driveInstructions;
    private SlidesInstructions slidesInstructions;

    /**
     * Initialize state
     *
     * @param state The state
     */
    public Maestro(State state) {
        this.state = state;
        this.slidesCalculator = new SlidesCalculator();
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
    public void process() throws StatePropertyNotFoundException {
        Instructions baseInstructions = new Instructions();
        HardwareManager hwManager = HardwareManager.getInstance();

        baseInstructions.setValue("drivePowerX", state.getValue(StateKeys.DRIVE_POWER_X));
        baseInstructions.setValue("drivePowerY", state.getValue(StateKeys.DRIVE_POWER_Y));
        baseInstructions.setValue("turnPower", state.getValue(StateKeys.TURN_POWER));

        if (hwManager.getGamepad1().a) {
            // TODO: Convert motor velocity from ticks/second to cm/seconds
            // TUNE THESE VALUES. They are in ticks per seconds, and need to be changed
            slidesCalculator.reset(1000, 2000, 500, 500, false);
        } else {
            baseInstructions.setValue("slidePower", state.getValue(StateKeys.SLIDE_POWER));
        }

        slidesCalculator.process(state, baseInstructions);

        this.driveInstructions = Translator.getDriveInstructions(baseInstructions);
        this.slidesInstructions = Translator.getSlidesInstructions(baseInstructions);

        updateOutput(driver, driveInstructions);
        updateOutput(slidesManipulator, slidesInstructions);
    }

    public void setDriver(IOutput driver) {
        this.driver = driver;
    }

    public void setSlidesManipulator(IOutput slidesManipulator) {
        this.slidesManipulator = slidesManipulator;
    }
}