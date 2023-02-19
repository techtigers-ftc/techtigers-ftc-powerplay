package team.techtigers.ftc.core.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.processors.ISubsystem;

public abstract class BaseOpMode extends LinearOpMode {
    protected State state;

    /**
     * Creates the HardwareManager
     *
     * @return An instance of the HardwareManager
     */
    protected abstract IHardwareManager createHardwareManager();

    /**
     * Get the inputs that will be used
     *
     * @return The inputs
     */
    protected abstract IInput configInputs();

    /**
     * Gets the subsystems that will be used
     *
     * @return The subsystems
     */
    protected abstract ISubsystem configSubsystems();

    /**
     * Sets any logs needed in code
     */
    protected abstract void setLogs() throws StatePropertyNotFoundException;

    /**
     * Get whether a debug server should be running
     *
     * @return A boolean representing whether a debug server should be running
     */
    protected Boolean enableDebugMode() {
        return false;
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
        state = new State();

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

        Servo clawServo = (Servo) hwManager.getHardware(Hardware.CLAW_SERVO);
        Servo leftIntake = (Servo) hwManager.getHardware(Hardware.INTAKE_SERVO_1);
        Servo rightIntake = (Servo) hwManager.getHardware(Hardware.INTAKE_SERVO_2);

        clawServo.setPosition(1);
        leftIntake.setPosition(0.5);
        rightIntake.setPosition(0.5);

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
