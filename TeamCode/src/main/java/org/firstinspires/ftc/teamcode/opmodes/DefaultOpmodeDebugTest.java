package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.debug.DebugValues;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;


@TeleOp(name = "DefaultOpmodeDebugTest", group = "Test")
public class DefaultOpmodeDebugTest extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
    }

    @Override
    protected IInput configInputs() {
        return new InputSet(new IInput[]{});
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{});
    }


    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        telemetry.addData("Param1",state.getValue(StateKeys.TUNER_PARAM_1));
        DebugValues.Set("tag", 0.0);
        DebugValues.Set("p",2.5);
        DebugValues.Set("i",3);
        telemetry.addData("tag",DebugValues.debugValues.get("tag"));
    }
}
