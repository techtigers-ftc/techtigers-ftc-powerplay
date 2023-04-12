package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;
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

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.DistanceSensorInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "DefaultOpmode", group = "Test")
public class DefaultOpmode extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
    }

    @Override
    protected IInput configInputs() {
        return new InputSet(new IInput[]{
                new TimeInput(),
                new DriverGamepadInput(),
                new ManipulatorGamepadInput("blue"),
//                new ImuInput(),
                new DistanceSensorInput(),
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
                new DeadwheelLocalizer(29.387, 7.3, 0, 0, 0),
                new CombinedLocalizer(0, 0, 0),
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
//                new Subsystem<ArmInstructions>(new ArmSubprocessor(), new IOutput[]{
//                        new ArmOutput(),
//                        new SlidesManipulatorOutput("vertical")
//                }),
//                new Subsystem<IntakeInstructions>(new IntakeSubprocessor(), new IOutput[]{
//                        new IntakeOutput(),
//                        new SlidesManipulatorOutput("horizontal")
//                }),
                new Subsystem<DriveInstructions>(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),
        });
    }

    /**
     * Sets any logs needed in code
     */
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
        telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
        telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);
        telemetry.addData("Left Encoder Ticks", HardwareManager.getInstance().getLeftFront().getCurrentPosition());
        telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getRightBack().getCurrentPosition());
        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition());
//        telemetry.addData("Vertical Slide ticks", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
//        telemetry.addData("Left Horiz Current", HardwareManager.getInstance().getLeftHorizontalSlide().getCurrentPosition());
//        telemetry.addData("Left Horiz Target", HardwareManager.getInstance().getLeftHorizontalSlide().getTargetPosition());
//        telemetry.addData("Right Horiz Current", HardwareManager.getInstance().getRightHorizontalSlide().getCurrentPosition());
//        telemetry.addData("Right Horiz Target", HardwareManager.getInstance().getRightHorizontalSlide().getTargetPosition());//        telemetry.addData("ARM X", state.getValue(StateKeys.ARM_POS_X));
//        telemetry.addData("Left Vert Current", HardwareManager.getInstance().getLeftVerticalSlide().getCurrentPosition());
//        telemetry.addData("Left Vert Target", HardwareManager.getInstance().getLeftVerticalSlide().getTargetPosition());
//        telemetry.addData("Right Vert Current", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
//        telemetry.addData("Right Vert Target", HardwareManager.getInstance().getRightVerticalSlide().getTargetPosition());//        telemetry.addData("ARM X", state.getValue(StateKeys.ARM_POS_X));
//        telemetry.addData("ARM Y", state.getValue(StateKeys.ARM_POS_Y));
//        telemetry.addData("ARM Z", state.getValue(StateKeys.ARM_POS_Z));
//        telemetry.addData("Intake Claw Pos", HardwareManager.getInstance().getIntakeClaw().getPosition());
//        telemetry.addData("Arm Claw Pos", HardwareManager.getInstance().getClawServo().getPosition());
//        telemetry.addData("Left Intake Pos", HardwareManager.getInstance().getLeftIntakeServo().getPosition());
//        telemetry.addData("Right Intake Pos", HardwareManager.getInstance().getRightIntakeServo().getPosition());
//        telemetry.addData("HORIZ Unsafe Mode", state.getValue(StateKeys.HORIZONTAL_SAFE_TOGGLE));
//        telemetry.addData("VERT Unsafe Mode", state.getValue(StateKeys.VERTICAL_SAFE_TOGGLE));
//        telemetry.addData("Distance", state.getValue(StateKeys.DISTANCE_SENSOR));
    }
}