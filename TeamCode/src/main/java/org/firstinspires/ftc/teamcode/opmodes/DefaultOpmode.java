package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.SwivelServoTestGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.SwivelCameraTargetingInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "DefaultTestOpmode", group = "Test")
public class DefaultOpmode extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        try {
            return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        } catch (Exception e) {
            throw new IllegalArgumentException("HARDWAREMANAGER EXCEPTION");
        }
    }

    @Override
    protected IInput configInputs() {

        double INITIAL_X = 88;
        double INITIAL_Y = 114;
        double INITIAL_HEADING = 0;
//        return InputBuilder.createInputs("left");
        return new InputSet(new IInput[]{
                new TimeInput(),
                new DriverGamepadInput(),
                new ImuInput(),
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
                new DeadwheelLocalizer(30.525, 6.904, INITIAL_X, INITIAL_Y, INITIAL_HEADING),
                new SwivelServoTestGamepadInput(),
//                new VuforiaLocalizer("left"),
                new VuforiaLocalizer("right"),
                new CombinedLocalizer(INITIAL_X, INITIAL_Y, INITIAL_HEADING),
//                new SwivelCameraTargetingInput()
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
                new Subsystem(new ArmSubprocessor(), new IOutput[]{
                        new ArmOutput(),
                        new SlidesManipulatorOutput("vertical")
                }),

                new Subsystem(new IntakeSubprocessor(), new IOutput[]{
                        new IntakeOutput(),
                        new SlidesManipulatorOutput("horizontal")
                }),
                new Subsystem(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),

                new Subsystem(new SwivelCameraSubprocessor(), new IOutput[]{
                        new SwivelCameraOutput(),
                })
        });
    }

    /**
     * Sets any logs needed in code
     */
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
        telemetry.addData("Robot Y: ", state.getValue(StateKeys.ROBOT_Y));
        telemetry.addData("Robot Heading: ", Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING)));


        telemetry.addData("Vuf X: ", state.getValue(StateKeys.RIGHT_CAM_ROBOT_X));
        telemetry.addData("Vuf Y: ", state.getValue(StateKeys.RIGHT_CAM_ROBOT_Y));

        telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180/Math.PI);
        telemetry.addData("Left Swivel: ", state.getValue(StateKeys.LEFT_SWIVEL_ANGLE));
        telemetry.addData("Right Swivel: ", state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE));
    }
}