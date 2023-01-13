package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.IInstructions;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.outputs.IOutput;

public class Subsystem<T> implements ISubsystem<T> {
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
        for (IOutput<T> output: outputs) {
            output.update(instruction);
        }
    }
}
