package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeSlidesInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulator;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DropperSubprocessor;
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
    private SlidesCalculator intakeSubprocessor;
    private DriverSubprocessor driverSubprocessor;
    private DropperSubprocessor dropperSubprocessor;

    private IOutput driverOutput;
    private IOutput verticalSlidesOutput;
    private IOutput horizontalSlidesOutput;
    private IOutput dropperOutput;

    /**
     * Initialize maestro
     *
     * @param state The state
     */

    public void initializeOutputs(HardwareManager hwManager){
        this.driverOutput = new MecanumDriver(
                hwManager.getLeftFront(),
                hwManager.getLeftBack(),
                hwManager.getRightFront(),
                hwManager.getRightBack()
        );
        this.horizontalSlidesOutput = new SlidesManipulator(
                hwManager.getLeftHorizontalSlide(),
                hwManager.getRightHorizontalSlide()
        );
        this.verticalSlidesOutput = new SlidesManipulator(
                hwManager.getLeftVerticalSlide(),
                hwManager.getRightVerticalSlide()
        );
    }

    public void initializeSubsystems(){
        this.intakeSubprocessor = new SlidesCalculator();
        this.driverSubprocessor = new DriverSubprocessor();
        this.dropperSubprocessor = new DropperSubprocessor();
    }

    /**
     * Generate a set of instructions
     */
    public void process(State state) throws StatePropertyNotFoundException {
        Instructions intakeInstructions = intakeSubprocessor.process(state);
        DriveInstructions driveInstructions = driverSubprocessor.process(state);
        DropperInstructions dropperInstructions = dropperSubprocessor.process(state);

        horizontalSlidesOutput.update(intakeInstructions);
        verticalSlidesOutput.update(dropperInstructions);
        driverOutput.update(driveInstructions);
    }
}