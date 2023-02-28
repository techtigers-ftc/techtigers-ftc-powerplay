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
    private SerialStep coneDrop() {
        return new SerialStep(new IStep[] {
                new IKFieldStep(126, 88, 37, 0.75),
                new IKRobotStep(27, 20, 88, 0.75),
                new IKFieldStep(154, -28, 88,0.5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
        });
    }

    private SerialStep coneReceive(double receiveHeight) {
        return new SerialStep(new IStep[] {
                new IKRobotStep(20, 0, 40, 0.5),
                new IKFieldStep(126, 78, receiveHeight, 0.75),
                new IKFieldStep(126, 88, receiveHeight, 0.5),
                new ActionStep(StateKeys.ARM_CLAW, 0, 0.35),
        });
    }

    @Override
    protected IInput configInputs() {
        Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 2.5, 2), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
        Pid[] SHORT_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.1, 0, 0), new Pid(-0.2, 0, 0)};
        Pid[] LONG_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.7, 2, 0), new Pid(-0.2, 0, 0)};
        IInput  baseInputs = super.configInputs();
        IStep[] steps;
        try {
            steps = new IStep[] {
                    new NoOpStep(0.1),
                    new ParallelStep(new IStep[] {
                        new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(124, 0, 0), LONG_X_PID),
                        new SerialStep(new IStep[] {
                            new IKRobotStep(20, 0, 83,1.5),
                            new IKRobotStep(20, 5, 83,0.3),
                            new IKRobotStep(20, 10, 83,0.3),
                            new IKRobotStep(20, 15, 83,0.3),
                            new IKRobotStep(20, 20, 83,0.3),
                            new IKRobotStep(20, 22, 83,0.3),
                        })
                    }),
                    new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0,0.01),
                    new IKFieldStep(154, -28, 83,0.5),
                    new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                    new ParallelStep(new IStep[] {
                        new P2PDriveStep(1, new Pose2D(124, 0, 0), new Pose2D(124, 24, 0), SHORT_Y_PID),
                        new IKRobotStep(20, 0, 30, 1),
                    }),
                    new IKFieldStep(126, 78, 16, 0.75),
                    new IKFieldStep(126, 88, 16, 0.5),
                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.35),
                    coneDrop(),
                    coneReceive(13),
                    coneDrop(),
                    coneReceive(10),
                    coneDrop(),
                    coneReceive(7),
                    coneDrop(),
                    new ParallelStep(new IStep[] {
                        new IKRobotStep(0, 0, 0, 1),
                        new P2PDriveStep(1.25, new Pose2D(124, 24, 0), new Pose2D(124, -60, 0), SHORT_Y_PID)
                    })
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
