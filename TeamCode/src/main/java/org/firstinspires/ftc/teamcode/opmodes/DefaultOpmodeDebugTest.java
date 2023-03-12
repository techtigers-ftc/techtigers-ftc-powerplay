package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.processors.ISubsystem;


@TeleOp(name = "DefaultOpmodeDebugTest", group = "Test")
public class DefaultOpmodeDebugTest extends BaseOpMode {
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
        telemetry.addData("Param1",state.getValue(StateKeys.TUNER_PARAM_1));
    }
}
