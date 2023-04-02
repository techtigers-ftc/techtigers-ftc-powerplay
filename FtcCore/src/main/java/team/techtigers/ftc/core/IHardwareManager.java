package team.techtigers.ftc.core;

/**
 * Contract for a class that manages the initialization and cleanup of all robot hardware
 */
public interface IHardwareManager {
    /**
     * @return a hardware object based on a given key
     */
    Object getHardware(Hardware key);

    void init(IUseHardware[] iUseHardware);

    void resetHorizontalEncoders();

    void cleanup();
}
