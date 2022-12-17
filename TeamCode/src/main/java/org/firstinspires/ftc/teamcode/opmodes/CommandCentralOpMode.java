package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Command Central", group = "Test")
public class CommandCentralOpMode extends BaseOpMode {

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

    @Override
    protected void initializeCamera() {
        return;
    }
}