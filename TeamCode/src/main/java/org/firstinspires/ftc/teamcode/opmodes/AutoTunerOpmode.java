package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.DriveAutoTunerInput;
import org.firstinspires.ftc.teamcode.inputs.TurnAutoTunerInput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoTunerGamepadInput;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "AutoTunerOpmode", group = "Test")
@Disabled
public class AutoTunerOpmode extends DefaultOpmode {
    private AutoTunerGamepadInput gamepadInput;
    private TurnAutoTunerInput tunerInput;
    private static final StateKeys TUNER_KEY = StateKeys.TUNER_PARAM_1;
    private static final double PARAM_DEFAULT = 28.409;
    private static final int PROFILE_COUNT = 1;

    @Override
    protected IInput configInputs() {
        SleeveDetection sleeveDetection = new SleeveDetection();
        gamepadInput = new AutoTunerGamepadInput(TUNER_KEY, PARAM_DEFAULT, PROFILE_COUNT);
        tunerInput = new TurnAutoTunerInput();

        return new InputSet(new IInput[]{
                new TimeInput(),
                gamepadInput,
                tunerInput,
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
                new CameraInput(sleeveDetection, StateKeys.CONE_POSITION),
                new DeadwheelLocalizer(28.409, 7.3, 0, 0, 0),
                new CombinedLocalizer(0, 0, 0),
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
//                new Subsystem(new ArmSubprocessor(), new IOutput[]{
//                        new ArmOutput(),
//                        new SlidesManipulatorOutput("vertical")
//                }),
//                new Subsystem(new IntakeSubprocessor(), new IOutput[]{
//                        new IntakeOutput(),
//                        new SlidesManipulatorOutput("horizontal")
//                }),
                new Subsystem(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),
        });
    }

    @Override
    protected void setLogs() {
        telemetry.addLine("------ TUNER ------");
        try {
            telemetry.addData("" + TUNER_KEY, state.getValue(TUNER_KEY));
//            telemetry.addData("" + StateKeys.TUNER_PARAM_2, state.getValue(StateKeys.TUNER_PARAM_2));
//            telemetry.addData("Left Gain", tunerInput.getGain()[0]);
//            telemetry.addData("Right Gain", tunerInput.getGain()[1]);
            telemetry.addData("Gain", tunerInput.getGain());
            telemetry.addData("Tuner Status", state.getValue(StateKeys.TUNER_STATUS));
            telemetry.addLine("------ RUN VALUES ------");
            telemetry.addData("Robot Heading", Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING)));
            telemetry.addData("Robot X", state.getValue(StateKeys.ROBOT_X));
            telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
            telemetry.addData("Left Encoder Ticks", HardwareManager.getInstance().getRightFront().getCurrentPosition());
            telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getRightBack().getCurrentPosition());
            telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition());
            telemetry.addData("# of tests", tunerInput.getAmountOfTests());
        } catch (StatePropertyNotFoundException e) {
            telemetry.addData("Error showing telemetry", e.getMessage());
        }
    }
}