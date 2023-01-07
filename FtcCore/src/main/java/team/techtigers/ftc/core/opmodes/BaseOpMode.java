package team.techtigers.ftc.core.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;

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
    protected abstract IInput configSubsystems();

    /**
     * Get whether a debug server should be running
     * @return A boolean representing whether a debug server should be running
     */
    protected Boolean enableDebugMode(){
        return false;
    }

    @Override
    public void runOpMode() {

    }
}
