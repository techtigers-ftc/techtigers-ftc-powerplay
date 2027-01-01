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

/**
 * Abstract opmode used to base all other opmodes
 */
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
    protected boolean enableDebugMode() {
        return true;
    }

    /**
     * @return If the opmode should reset the horizontal slides
     */
    protected boolean resetHorizontals() {
        return false;
    }

    @Override
    public void runOpMode() {
        // Create state
        state = State.initialize();

        // Create HardwareManager
        IHardwareManager hwManager = createHardwareManager();
        // Create inputs and subsystems
        ElapsedTime time = new ElapsedTime();
        IInput rootInput = configInputs();
        ISubsystem rootSubsystem = configSubsystems();

        // Initialize HardwareManager with the correct configs
        hwManager.init(new IUseHardware[]{
                rootInput,
                rootSubsystem
        });

        if (resetHorizontals()) {
            hwManager.resetHorizontalEncoders();
        }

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
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        // Set Telemetry Logger
        TelemetryWriter.setTelemetry(telemetry);

        telemetry.addLine("Ready to go!");
        telemetry.update();

        waitForStart();


        while (opModeIsActive()) {

            try {
                double lastTime = time.milliseconds();
                rootInput.update(state);
                rootSubsystem.process(state);
                rootSubsystem.update();
                setLogs();
                double cycleTime = time.milliseconds() - lastTime;
                telemetry.addData("Cycle Time", cycleTime);
                telemetry.update();
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("A state property was not found: " + e.getMessage());
            }
        }
        hwManager.cleanup();
    }
}
