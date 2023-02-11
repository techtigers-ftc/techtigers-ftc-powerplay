package team.techtigers.ftc.core.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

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

    /**
     * Creates the HardwareManager
     * @return An instance of the HardwareManager
     */
    protected abstract IHardwareManager createHardwareManager();

    /**
     * Get the inputs that will be used
     * @return The inputs
     */
    protected abstract IInput configInputs();

    /**
     * Gets the subsystems that will be used
     * @return The subsystems
     */
    protected abstract ISubsystem configSubsystems();

    /**
     * Get whether a debug server should be running
     * @return A boolean representing whether a debug server should be running
     */
    protected Boolean enableDebugMode(){
        return true;
    }

    @Override
    public void runOpMode() {
        TelemetryWriter.setTelemetry(telemetry);
        // Create inputs and subsystems
        IInput rootInput = configInputs();
        ISubsystem rootSubsystem = configSubsystems();

        // Create HardwareManager
        IHardwareManager hwManager = createHardwareManager();

        // Initialize HardwareManager with the correct configs
        // TODO: Pass the IUseHardware arrays from the inputs and subsystems
        hwManager.init(new IUseHardware[]{/* add all the inputs and outputs in here*/});

        // Create state
        State state = new State();

        // Start Debug Server if necessary

            DebugServer server = new DebugServer(state);
            server.start();


        // Initialize all inputs
        rootInput.init(state);

        telemetry.addLine("Ready to go!");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()){
            try {
                rootInput.update(state);
                rootSubsystem.process(state);
                rootSubsystem.update();
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("A state property was not found");
            }
        }
    }
}
