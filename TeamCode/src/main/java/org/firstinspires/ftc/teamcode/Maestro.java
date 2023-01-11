package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * This is the Maestro, which gives tasks to the Outputs
 *
 * NOTE: This class is being replaced with a subsystems passed to SubsystemSet in the new design.
 * This class is only here for reference
 */
public class Maestro {

    private final IntakeSubprocessor intakeSubprocessor;
    private final DriverSubprocessor driverSubprocessor;
    private final ArmSubprocessor armSubprocessor;

    private final MecanumDriverOutput driverOutput;
    private final SlidesManipulatorOutput verticalSlidesOutput;
    private final SlidesManipulatorOutput horizontalSlidesOutput;
    private final ArmOutput armOutput;
    private final IntakeOutput intakeOutput;

    /**
     * Initialize output systems and sub processors controlled by the maestro.
     *
     * @param hwManager A reference to the HardwareManager for outputs to be initialized
     */
    public Maestro(HardwareManager hwManager) {
        // TODO: Add remaining outputs for the robot
        this.driverOutput = new MecanumDriverOutput(
                hwManager.getLeftFront(),
                hwManager.getLeftBack(),
                hwManager.getRightFront(),
                hwManager.getRightBack()
        );
        this.horizontalSlidesOutput = new SlidesManipulatorOutput(
                hwManager.getLeftHorizontalSlide(),
                hwManager.getRightHorizontalSlide()
        );
        this.verticalSlidesOutput = new SlidesManipulatorOutput(
                hwManager.getLeftVerticalSlide(),
                hwManager.getRightVerticalSlide()
        );

        this.armOutput = new ArmOutput(
                hwManager.getRotationServo(),
                hwManager.getLeftBaseServo(),
                hwManager.getRightBaseServo(),
                hwManager.getJointServo(),
                hwManager.getClawServo()
        );
        this.intakeOutput = new IntakeOutput(
                hwManager.getLeftIntakeServo(),
                hwManager.getRightIntakeServo()
        );

        this.intakeSubprocessor = new IntakeSubprocessor();
        this.driverSubprocessor = new DriverSubprocessor();
        this.armSubprocessor = new ArmSubprocessor();
    }

    /**
     * Orchestrate the behavior of the robot based on user and environmental inputs.
     *
     * @param state current state of the robot
     */
    public void process(State state) throws StatePropertyNotFoundException {
        IntakeInstructions intakeInstructions = intakeSubprocessor.process(state);
        DriveInstructions driveInstructions = driverSubprocessor.process(state);
        ArmInstructions armInstructions = armSubprocessor.process(state);

        horizontalSlidesOutput.update(intakeInstructions);
        verticalSlidesOutput.update(armInstructions);
        driverOutput.update(driveInstructions);
        armOutput.update(armInstructions);
        intakeOutput.update(intakeInstructions);
    }
}