package team.techtigers.ftc.core;

/**
 * Used to denote an input or output that requires references to hardware
 */
public interface IUseHardware {
    /**
     * @return an array containing all hardware required
     */
    Hardware[] getRequiredHardware();

    /**
     * Sets the hardware references in class variables
     *
     * @param hardwareManager The hardware manager with the references
     */
    void setHardware(IHardwareManager hardwareManager);
}






