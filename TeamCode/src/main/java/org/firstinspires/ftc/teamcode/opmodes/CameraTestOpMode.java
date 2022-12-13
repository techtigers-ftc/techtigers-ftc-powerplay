package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;

@TeleOp(name = "Camera Test", group = "Test")
public class CameraTestOpMode extends BaseOpMode{
    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs() {
        return InputBuilder.createInputs();
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }
}
