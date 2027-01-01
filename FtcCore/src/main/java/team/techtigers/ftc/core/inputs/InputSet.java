package team.techtigers.ftc.core.inputs;

import java.util.ArrayList;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Class that will update the values of all the inputs
 */
public class InputSet implements IInput {
    IInput[] inputs;

    /**
     * Initializes the inputs and the state objects
     *
     * @param inputs The list of inputs that will update values in the state
     */
    public InputSet(IInput[] inputs) {
        if (inputs == null) {
            throw new IllegalArgumentException("Null inputs (Argument 1)");
        }
        this.inputs = inputs;
    }

    /**
     * Calls the init function on all of the inputs
     *
     * @param state The object that holds the current state
     */
    public void init(State state) {
        if (state == null) {
            throw new IllegalArgumentException("Null state (Argument 1)");
        }

        for (IInput input : this.inputs) {
            input.init(state);
        }
    }

    /**
     * Calls the update function on all of the inputs
     *
     * @param state The object that holds the current state
     */
    public void update(State state) throws StatePropertyNotFoundException {
        if (state == null) {
            throw new IllegalArgumentException("Null state (Argument 1)");
        }

        for (IInput input : this.inputs) {
            input.update(state);
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {

        ArrayList<Hardware> requiredHardware = new ArrayList<>();

        for (IUseHardware user : inputs) {
            for (Hardware hardware : user.getRequiredHardware()) {
                if (!requiredHardware.contains(hardware)) {
                    requiredHardware.add(hardware);
                }
            }
        }
        return requiredHardware.toArray(new Hardware[requiredHardware.size()]);
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        for (IUseHardware user : inputs) {
            user.setHardware(hardwareManager);
        }
    }
}
