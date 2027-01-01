package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IInstructions;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.outputs.IOutput;

/**
 * Used to group a subprocessor and outputs together. Represents a section of the robot
 *
 * @param <T> The type of instructions the subsystem uses
 */
public class Subsystem<T> implements ISubsystem<T>, IUseHardware {
    private final ISubprocessor<T> processor;
    private final IOutput<T>[] outputs;
    private T instruction;

    public Subsystem(ISubprocessor<T> processor, IOutput<T>[] outputs) {
        this.processor = processor;
        this.outputs = outputs.clone();
    }

    @Override
    public void process(State state) throws StatePropertyNotFoundException {
        instruction = processor.process(state);
    }

    @Override
    public void update() throws StatePropertyNotFoundException {
        for (IOutput<T> output : outputs) {
            output.update(instruction);
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        Hardware[] hardwares = new Hardware[]{};
        for (IUseHardware output : outputs) {
            hardwares = push(hardwares, output.getRequiredHardware());
        }

        return hardwares;
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        for (IUseHardware output : outputs) {
            output.setHardware(hardwareManager);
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
