package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "Left Bonus Auto", group = "TEST")
public class LeftBonusAutoOpmode extends DefaultOpmode {
    private static final Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 1, 2), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
    private static final Pid[] SHORT_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.1, 0, 0), new Pid(-0.2, 0, 0)};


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
                    new NoOpStep(0.1),
                    new ParallelStep(new IStep[] {
                        new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(124, 0, 0), LONG_X_PID),
                        new SerialStep(new IStep[] {
                            new IKRobotStep(20, 0, 88,1.5),
                            new IKRobotStep(20, 5, 88,0.3),
                            new IKRobotStep(20, 10, 88,0.3),
                            new IKRobotStep(20, 15, 88,0.3),
                            new IKRobotStep(20, 20, 88,0.3),
                            new IKRobotStep(20, 22, 88,0.3),
                        })
                    }),
//                    new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0,0.01),
                    new IKFieldStep(147, -22, 88,1),
                    new ActionStep(StateKeys.ARM_CLAW, 1, 1),
//                    new P2PDriveStep(1, new Pose2D(124, 0, 0), new Pose2D(124, 24, 0), SHORT_Y_PID),
//                    new NoOpStep(1),
//                    new IKStep(143, -18, 85, 4),
//                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.5),

////                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.2),
////                    coneDrop(4),
////                    coneDrop(2),
////                    coneDrop(-6),
////                    coneDrop(-10),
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
