package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * A Subsystem that runs a set of other subsystems
 */
public class SubsystemSet implements ISubsystem{
    private final ISubsystem[] subsystems;

    /**
     * Initializes the SubsystemSet
     * @param subsystems The subsystems that will be run
     */
    public SubsystemSet(ISubsystem[] subsystems) {
        this.subsystems = subsystems;
    }

    @Override
    public void process(State state) throws StatePropertyNotFoundException {
        for (ISubsystem subsystem: subsystems) {
            subsystem.process(state);
        }
    }

    @Override
    public void update() throws StatePropertyNotFoundException {
        for (ISubsystem subsystem: subsystems) {
            subsystem.update();
        }
    }
}
