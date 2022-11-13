package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.IntakeSlidesInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.subprocesses.SlidesCalculator;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import org.firstinspires.ftc.teamcode.output_instructions.DropperInstructions;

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

    private IOutput intakeSlidesManipulator;
    private IOutput dropper;
    private IOutput intakeManipulator;
    private DriveInstructions driveInstructions;
    private SlidesInstructions slidesInstructions;
    private IntakeSlidesInstructions intakeSlidesInstructions;
    private IntakeInstructions intakeInstructions;
    private DropperInstructions dropperInstructions;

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
        baseInstructions.setValue("slidePower", state.getValue(StateKeys.SLIDE_POWER));
        baseInstructions.setValue("intakeSlidePower", state.getValue(StateKeys.INTAKE_SLIDE_POWER));
        baseInstructions.setValue("intakePower",state.getValue(StateKeys.INTAKE_POWER));
//        baseInstructions.setValue("dropperRotation", state.getValue(StateKeys.DROPPER_ROTATION));
//        baseInstructions.setValue("dropperExtension", state.getValue(StateKeys.DROPPER_EXTENSION));
//        baseInstructions.setValue("dropperClaw", state.getValue(StateKeys.DROPPER_CLAW));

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
//        this.intakeSlidesInstructions = Translator.getIntakeSlidesInstructions(baseInstructions);
        this.intakeInstructions = Translator.getIntakeInstructions(baseInstructions);
//        this.dropperInstructions = Translator.getDropperInstructions(baseInstructions);

        updateOutput(driver, driveInstructions);
        updateOutput(slidesManipulator, slidesInstructions);
//        updateOutput(intakeSlidesManipulator, intakeSlidesInstructions);
        updateOutput(intakeManipulator,intakeInstructions);
//        updateOutput(dropper, dropperInstructions);
    }

    public void setDriver(IOutput driver) {
        this.driver = driver;
    }

    public void setSlidesManipulator(IOutput slidesManipulator) {
        this.slidesManipulator = slidesManipulator;
    }

    public void setIntakeSlidesManipulator(IOutput intakeSlidesManipulator) {
        this.intakeSlidesManipulator = intakeSlidesManipulator;
    }

    public void setIntakeManipulator(IOutput intakeManipulator){
        this.intakeManipulator = intakeManipulator;
    }

    public void setDropper(IOutput dropper) {
        this.dropper = dropper;
    }
}