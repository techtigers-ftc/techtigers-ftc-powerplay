package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.DriveAutoTunerInput;
import org.firstinspires.ftc.teamcode.inputs.TunerInput;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.TunerGamepadInput;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "AutoTunerOpmode", group = "Test")
public class AutoTunerOpmode extends DefaultOpmode {
    private TunerGamepadInput gamepadInput;
    private DriveAutoTunerInput tunerInput;
    private static final StateKeys[] TUNER_KEYS = new StateKeys[]{
            StateKeys.TUNER_PARAM_1,
    };
    private static final double[] PARAM_DEFAULTS = new double[]{
            1,
    };
    private static final int PROFILE_COUNT = 1;

    @Override
    protected IInput configInputs() {
        SleeveDetection sleeveDetection = new SleeveDetection();
        gamepadInput = new TunerGamepadInput(TUNER_KEYS, PARAM_DEFAULTS, PROFILE_COUNT);
        tunerInput = new DriveAutoTunerInput();

        return new InputSet(new IInput[]{
                new TimeInput(),
                gamepadInput,
                tunerInput,
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
                new CameraInput(sleeveDetection, StateKeys.CONE_POSITION),
                new DeadwheelLocalizer(29.633, 7.3, 0, 0, 0),
                new CombinedLocalizer(0, 0, 0),
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
                new Subsystem(new ArmSubprocessor(), new IOutput[]{
                        new ArmOutput(),
                        new SlidesManipulatorOutput("vertical")
                }),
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
            telemetry.addData("Multiplier ", gamepadInput.getMultiplier());
            telemetry.addData("Action", state.getValue(StateKeys.TUNER_ACTION));
            telemetry.addData("Selected Param", gamepadInput.getStateKey());
            for (StateKeys tunerKey : TUNER_KEYS) {
                telemetry.addData("" + tunerKey, state.getValue(tunerKey));
            }
            telemetry.addData("Tuner Status", state.getValue(StateKeys.TUNER_STATUS));
            telemetry.addData("Tuner Cancel", state.getValue(StateKeys.TUNER_CANCEL));
            telemetry.addLine("------ RUN VALUES ------");
//            telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
//            telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
            if (state.getValue(StateKeys.TUNER_AUTO_ADJUST) == 1) {
                state.setValue(StateKeys.TUNER_PARAM_1, state.getValue(StateKeys.TUNER_PARAM_1) * tunerInput.getGain());
            }
            telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);
            telemetry.addData("# of tests", tunerInput.getAmountOfTests());
            telemetry.addData("Gain", tunerInput.getGain());
        } catch (StatePropertyNotFoundException e) {
            telemetry.addData("Error showing telemetry", e.getMessage());
        }
    }
}