package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.outputs.DropperOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DropperSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import org.firstinspires.ftc.teamcode.outputinstructions.DropperInstructions;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * This is the Maestro, which gives tasks to the Outputs
 */
public class Maestro {
//    private final IntakeSubprocessor intakeSubprocessor;
//    private final DriverSubprocessor driverSubprocessor;
    private final DropperSubprocessor dropperSubprocessor;

//    private final MecanumDriverOutput driverOutput;
//    private final SlidesManipulatorOutput verticalSlidesOutput;
//    private final SlidesManipulatorOutput horizontalSlidesOutput;
    private final DropperOutput dropperOutput;

    /**
     * Initialize output systems and sub processors controlled by the maestro.
     *
     * @param hwManager A reference to the HardwareManager for outputs to be initialized
     */
    public Maestro(HardwareManager hwManager) throws ArticulationProfileBuilderException {
        // TODO: Add remaining outputs for the robot
//        this.driverOutput = new MecanumDriverOutput(
//                hwManager.getLeftFront(),
//                hwManager.getLeftBack(),
//                hwManager.getRightFront(),
//                hwManager.getRightBack()
//        );
//        this.horizontalSlidesOutput = new SlidesManipulatorOutput(
//                hwManager.getLeftHorizontalSlide(),
//                hwManager.getRightHorizontalSlide()
//        );
//        this.verticalSlidesOutput = new SlidesManipulatorOutput(
//                hwManager.getLeftVerticalSlide(),
//                hwManager.getRightVerticalSlide()
//        );

        this.dropperOutput = new DropperOutput(
                hwManager.getRotationServo(),
                hwManager.getLeftBaseServo(),
                hwManager.getRightBaseServo(),
                hwManager.getJointServo(),
                hwManager.getClawServo()
        );

        //TODO:FIX Number of servos is not aligned with number of servo on actual robot
        //this.dropperOutput = new DropperOutput();

//        this.intakeSubprocessor = new IntakeSubprocessor();
//        this.driverSubprocessor = new DriverSubprocessor();
        this.dropperSubprocessor = new DropperSubprocessor();
    }

    /**
     * Orchestrate the behavior of the robot based on user and environmental inputs.
     *
     * @param state current state of the robot
     */
    public void process(State state){

        DropperInstructions dropperInstructions = null;
        try {
            //IntakeInstructions intakeInstructions = intakeSubprocessor.process(state);
//        DriveInstructions driveInstructions = driverSubprocessor.process(state);
            dropperInstructions = dropperSubprocessor.process(state);
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }


        try {
            //        horizontalSlidesOutput.update(intakeInstructions);
//        verticalSlidesOutput.update(dropperInstructions);
//        driverOutput.update(driveInstructions);
            dropperOutput.update(dropperInstructions);
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }
    }
}