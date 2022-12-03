package org.firstinspires.ftc.teamcode.autoOps;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.IStep;

@TeleOp(name = "Command Central", group = "test")
public class BaseAutoOp extends BaseOpMode {
    IStep[] steps;

    public BaseAutoOp(IStep[] steps) {
       this.steps = steps;
    }

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs() {
        return InputBuilder.createInputs(steps);
    }
}
