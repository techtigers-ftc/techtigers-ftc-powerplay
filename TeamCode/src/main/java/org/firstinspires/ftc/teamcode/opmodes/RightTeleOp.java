package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;

/**
 * The tele-op for the right side of the field
 */
@TeleOp(name = "Right TeleOp", group = "Test")
public class RightTeleOp extends BaseOpMode {
    @Override
    protected String getSide() {
        return "right";
    }

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs(String config) {
        return InputBuilder.createInputs(config);
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }
}