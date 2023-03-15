package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * A Subsystem that runs a set of other subsystems
 */
public class SubsystemSet implements ISubsystem, IUseHardware {
    private final ISubsystem[] subsystems;

    /**
     * Initializes the SubsystemSet
     *
     * @param subsystems The subsystems that will be run
     */
    public SubsystemSet(ISubsystem[] subsystems) {
        this.subsystems = subsystems;
    }

    @Override
    public void process(State state) throws StatePropertyNotFoundException {
        for (ISubsystem subsystem : subsystems) {
            subsystem.process(state);
        }
    }

    @Override
    public void update() throws StatePropertyNotFoundException {
        for (ISubsystem subsystem : subsystems) {
            subsystem.update();
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        Hardware[] hardwares = new Hardware[]{};

        for (IUseHardware subsystem : subsystems) {
            hardwares = push(hardwares, subsystem.getRequiredHardware());
        }

        return hardwares;
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        for (IUseHardware subsystem : subsystems) {
            subsystem.setHardware(hardwareManager);
        }
    }

    /**
     * Extends the length of an array with another Hardware array
     *
     * @param array The original array
     * @param push  The array to be added
     * @return The new array with the additional outputs
     */
    private static Hardware[] push(Hardware[] array, Hardware[] push) {
        Hardware[] longer = new Hardware[array.length + push.length];
        System.arraycopy(array, 0, longer, 0, array.length);

        for (int index = 0; index < push.length; index++) {
            longer[array.length + index] = push[index];
        }

        return longer;
    }
}
