package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.TunerInput;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.TunerGamepadInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "LocalizerTunerOpmode", group = "Test")
@Disabled
public class LocalizerTunerOpmode extends DefaultOpmode {
    private TunerGamepadInput gamepadInput;
    private static final StateKeys[] TUNER_KEYS = new StateKeys[]{
            StateKeys.TUNER_PARAM_1,
            StateKeys.TUNER_PARAM_2,
    };
    private static final double[] PARAM_DEFAULTS = new double[]{
            300,
            20,
    };
    private static final int PROFILE_COUNT = 1;

    @Override
    protected IInput configInputs() {
        SleeveDetection sleeveDetection = new SleeveDetection();
        this.gamepadInput = new TunerGamepadInput(TUNER_KEYS, PARAM_DEFAULTS, PROFILE_COUNT);

        return new InputSet(new IInput[]{
                new TimeInput(),
                this.gamepadInput,
                new TunerInput(),
//                new ImuInput(),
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
//                new Subsystem(new SwivelCameraSubprocessor(), new IOutput[]{
//                        new SwivelCameraOutput(),
//                }),
        });
    }

    @Override
    protected void setLogs(){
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
//            telemetry.addData("IK X: ", state.getValue(StateKeys.ARM_POS_X));
//            telemetry.addData("IK Y", state.getValue(StateKeys.ARM_POS_Y));
//            telemetry.addData("IK Z", state.getValue(StateKeys.ARM_POS_Z));
            telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
            telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
            telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);
//            telemetry.addData("IMU Heading", state.getValue(StateKeys.IMU_ROBOT_HEADING) * 180 / Math.PI);
        } catch (StatePropertyNotFoundException e) {
            telemetry.addData("Error showing telemetry", e.getMessage());
        }
    }
    @Override
    public void runOpMode() {
        // Create inputs and subsystems
        IInput rootInput = configInputs();
        ISubsystem rootSubsystem = configSubsystems();

        // Create HardwareManager
        IHardwareManager hwManager = createHardwareManager();

        // Initialize HardwareManager with the correct configs
        hwManager.init(new IUseHardware[]{
                rootInput,
                rootSubsystem
        });

        // Create state
        state = State.initialize();

        // Start Debug Server if necessary
        if (enableDebugMode()) {
            DebugServer server = new DebugServer(state);
            server.start();
        }

        // Initialize all inputs
        rootInput.init(state);
        try {
            rootSubsystem.process(state);
            rootSubsystem.update();
        } catch (StatePropertyNotFoundException e) {
            throw new IllegalArgumentException("A state property was not found: " + e.getMessage());
        }

        // Set Telemetry Logger
        TelemetryWriter.setTelemetry(telemetry);

        telemetry.addLine("Ready to go!");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            try {
                rootInput.update(state);
                rootSubsystem.process(state);
                rootSubsystem.update();
                setLogs();
                telemetry.update();
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("A state property was not found: " + e.getMessage());
            }
        }
        hwManager.cleanup();
    }
}