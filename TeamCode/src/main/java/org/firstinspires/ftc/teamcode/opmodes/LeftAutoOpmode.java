package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.opmodes.steps.LeftParkingStep;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "Left Auto", group = "TEST")
@Disabled
public class LeftAutoOpmode extends DefaultOpmode {
    private static final Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 0.000004, 1), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
    private static final Pid[] SHORT_Y_PID = new Pid[] {new Pid(0.02, 0, 0), new Pid(0.08, 0.00001, 0), new Pid(-1, 0, 0)};

    private SerialStep coneDrop(double dropHeight) {
        return new SerialStep(new IStep[] {
                new NoOpStep(0.1),
                new IKRobotStep(121, 46.5, 15, 1.5),
                new IKRobotStep(121, 66.5, dropHeight, 0.5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                new IKRobotStep(121, 66.5, 30, 0.5),
                new IKRobotStep(153, -13, 87, 1.5),
                new ActionStep(StateKeys.ARM_CLAW, 0, 0.5),
        });
    }

    @Override
    protected IInput configInputs() {
        IInput  baseInputs = super.configInputs();
        IStep[] steps;
        try {
            steps = new IStep[] {
//                    new NoOpStep(0.1),
//                    new ActionStep(StateKeys.ARM_CLAW, 1, 1),
//                    new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(121, 0, 0), LONG_X_PID),
////                    new P2PDriveStep(2, new Pose2D(121, 0, 0), new Pose2D(121, 21, 0), SHORT_Y_PID),
//                    new IKStep(143, -18, 85, 4),
//                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.5),
////                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.2),
////                    coneDrop(4),
////                    coneDrop(2),
////                    coneDrop(-6),
////                    coneDrop(-10),


                    new NoOpStep(0.1),
                    new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                    new IKRobotStep(28, -21, 35, 3),
                    new ActionStep(StateKeys.ARM_CLAW, 0, 1),
                    new IKRobotStep(5, 0, 0, 1),
                    new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(71, 0, 0), LONG_X_PID),
                    new LeftParkingStep(StateKeys.CONE_POSITION, "left")
            };
        } catch (ProfileCalculationException e) {
            throw new RuntimeException(e.getMessage());
        }

        SleeveDetection sleeveDetection = new SleeveDetection();
        IInput layer2 = new InputSet(new IInput[]{
                new CameraInput(sleeveDetection, StateKeys.CONE_POSITION),
                new AutoOpInput(steps)
        });
        return new InputSet(new IInput[]{baseInputs, layer2});
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
        telemetry.addData("SLEeve POS:", state.getValue(StateKeys.CONE_POSITION));
    }
}
