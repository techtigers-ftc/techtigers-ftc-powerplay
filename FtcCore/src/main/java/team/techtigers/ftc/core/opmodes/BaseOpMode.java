package team.techtigers.ftc.core.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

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
                telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
                telemetry.addData("Robot Y: ", state.getValue(StateKeys.ROBOT_Y));
                telemetry.addData("Robot Heading: ", Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING)));


                telemetry.addData("Vuf X: ", state.getValue(StateKeys.RIGHT_CAM_ROBOT_X));
                telemetry.addData("Vuf Y: ", state.getValue(StateKeys.RIGHT_CAM_ROBOT_Y));

                telemetry.addData("Cycle Time (MS): ", timer.milliseconds() - currentTime);
                telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180/Math.PI);
                telemetry.addData("Left Swivel: ", state.getValue(StateKeys.LEFT_SWIVEL_ANGLE));
                telemetry.addData("Right Swivel: ", state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE));

                setLogs();
                telemetry.update();
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("A state property was not found: " + e.getMessage());
            }
        }
    }
}
