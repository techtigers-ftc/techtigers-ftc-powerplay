package team.techtigers.ftc.core;

/**
 * Contract for a class that manages the initialization and cleanup of all robot hardware
 */
public interface IHardwareManager {

    /**
     * Initializes hardware on the robot. Gets the hardware from the inputs and outputs to set in
     * the hardware manager. Then sets the necessary hardware back in the inputs and outputs
     * @param hardware All the hardware required for the robot
     */
    void init(IUseHardware[] hardware);
    /**
     * returns a hardware object based on a given key
     */
    Object getHardware(String key);
}
