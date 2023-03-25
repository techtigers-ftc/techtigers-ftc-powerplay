package team.techtigers.ftc.core.opmodes;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.processors.ISubsystem;

public class TunerOpMode extends BaseOpMode{
    @Override
    protected IHardwareManager createHardwareManager() {
        return null;
    }

    @Override
    protected IInput configInputs() {
        return null;
    }

    @Override
    protected ISubsystem configSubsystems() {
        return null;
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {

    }
}
