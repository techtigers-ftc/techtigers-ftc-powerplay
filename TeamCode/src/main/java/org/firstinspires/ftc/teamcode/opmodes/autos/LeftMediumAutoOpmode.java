package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.steps.AlignToStackStep;
import org.firstinspires.ftc.teamcode.opmodes.steps.LeftParkingStep;
import org.firstinspires.ftc.teamcode.opmodes.steps.P2PExceptionStep;
import org.firstinspires.ftc.teamcode.opmodes.steps.SlidesExtensionStep;
import org.firstinspires.ftc.teamcode.opmodes.steps.TurnAdjustStep;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.PoseStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "Left Medium", group = "Left")
public class LeftMediumAutoOpmode extends DefaultAutoOpmode {
    public static double CONE_DIAMETER = 12;

    private SerialStep coneDrop(int nextHeight) {
        return coneDrop(nextHeight, 1.5);
    }

    private SerialStep coneDrop(int nextHeight, double dropDuration) {
        double intakeDuration = nextHeight == 1? 2: 1.8;

        return new SerialStep(new IStep[]{
                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, nextHeight, 1.2),
                        new IKFieldStep(120, 120, 53, dropDuration, 3),
                }),
                new ParallelStep(new IStep[]{
                        new SerialStep(new IStep[] {
                                new ActionStep(StateKeys.ARM_CLAW, 1, 0.1),
                                new IKRobotStep(0, 0, 0, 1.5, 1),
                        }),
                        new SerialStep(new IStep[]{
                                new SlidesExtensionStep(),
                                new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, intakeDuration),
                        })
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.3),
        });
    }

    private SerialStep firstDrop() {
        return new SerialStep(new IStep[]{
                new ParallelStep(new IStep[]{
                        new SerialStep(new IStep[]{
                                new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 5, 1.2),
                                new SlidesExtensionStep(),
                                new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, 1.8),
                        }),
                        new SerialStep(new IStep[]{
                                new IKFieldStep(120, 120, 53, 0.5, 1),
                                new ActionStep(StateKeys.ARM_CLAW, 1, 0.1),
                                new IKRobotStep(0, 0, 0, 2, 1),
                        }),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.3),
        });
    }

    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        double heading = 0;
        try {
            heading = Math.PI/2 + Math.atan((state.getValue(StateKeys.ROBOT_X)-150)/(CONE_DIAMETER-state.getValue(StateKeys.ROBOT_Y)));
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }
        return new IStep[]{
                new NoOpStep(0.5),
                new AlignToStackStep(91, 15, Math.PI),
                new NoOpStep(0.1),
                new ParallelStep(new IStep[] {
                        new SerialStep(new IStep[] {
                                new P2PDriveStep(2.3, 1),
//                                new P2PExceptionStep(),
                                new P2PDriveStep(1.25, 2),
                        }),
                        new SerialStep(new IStep[] {
                                new ActionStep(StateKeys.INTAKE_GOTO_POS, 1.5, 0.5),
                                new IKRobotStep(-20, -20, 53, 2, 3),
                        }),
                }),

                firstDrop(),
                coneDrop(4),
                coneDrop(3),
                coneDrop(2),
                coneDrop(1),

                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 3, 0.5),
                        new IKFieldStep(120, 120, 53, 1.5, 3),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.3),
                new ParallelStep(new IStep[]{
                        new IKRobotStep(0, 0, 0, 1, 1),
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 1.5, 0.5),
                        new LeftParkingStep(StateKeys.CONE_POSITION),
                }),
                new ActionStep(StateKeys.INTAKE_GOTO_POS, 1, 0.5),
        };
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("Cones Remaining", state.getValue(StateKeys.CONES_LEFT));
        telemetry.addData("Is stack standing", state.getValue(StateKeys.ARE_CONES_INTACT));
        telemetry.addData("Park Pos", state.getValue(StateKeys.CONE_POSITION));
    }
}
