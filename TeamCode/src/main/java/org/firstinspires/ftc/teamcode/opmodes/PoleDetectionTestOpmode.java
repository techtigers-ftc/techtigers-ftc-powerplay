package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.PoleDetection;
import org.firstinspires.ftc.teamcode.opmodes.steps.LeftParkingStep;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;
import team.techtigers.ftc.core.utils.Pid;

@TeleOp(name = "PoleDetectionTestOpmode", group = "Test")
public class PoleDetectionTestOpmode extends DefaultOpmode {

//    PoleDetectionTestOpmode() {
//        super();
//        state.setValue(StateKeys.YELLOW_AMOUNT, 0);
//    }

    @Override
    protected IInput configInputs() {
        IInput  baseInputs = super.configInputs();


        PoleDetection pd = new PoleDetection(state);
        IInput layer2 = new InputSet(new IInput[]{
                new CameraInput(pd, StateKeys.YELLOW_AMOUNT),
        });
        return new InputSet(new IInput[]{baseInputs, layer2});
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
//        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
//        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
//        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
        telemetry.addData("Distance to pole:", state.getValue(StateKeys.YELLOW_AMOUNT));
        telemetry.addData("Hue:", state.getValue(StateKeys.TEST_HUE));
        telemetry.addData("Saturation:", state.getValue(StateKeys.TEST_SATURATION));
        telemetry.addData("Value:", state.getValue(StateKeys.TEST_VALUE));
    }
}
