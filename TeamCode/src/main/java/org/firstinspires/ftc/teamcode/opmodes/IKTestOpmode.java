package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;

@TeleOp(name = "Inverse Kinematics Test", group = "TEST")
@Disabled
public class IKTestOpmode extends DefaultOpmode {

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("Delta Right Ticks", state.getValue(StateKeys.DELTA_RIGHT_DIST));
        telemetry.addData("Delta Left Ticks", state.getValue(StateKeys.DELTA_LEFT_DIST));
        telemetry.addData("Delta Back Ticks", state.getValue(StateKeys.DELTA_BACK_DIST));
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
        telemetry.addData("SLIDE power:", state.getValue(StateKeys.ARM_SLIDE_POSITION_CHANGE));
    }
}
