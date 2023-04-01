package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.PoseStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "DRIVE TEST", group = "TEST")
public class DriveTestAutoOpmode extends DefaultAutoOpmode {

    private SerialStep coneDrop(int height) {
        return new SerialStep(new IStep[]{
                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, 2.5),
                        new IKRobotStep(0, 0, 0, 0.5),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.3),
                new ParallelStep(new IStep[] {
                        new SerialStep(new IStep[] {
//                                new IKRobotStep(0, 0, 30, 0.6),
//                                new IKFieldStep(155, 33, 80, 1.3),
                                new IKFieldStep(155, 33, 80, 4),
                        }),
                        new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, height, 0.5),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.3),
        });
    }

    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.5),
//                new PoseStep(0, 90, 0),
//                new P2PDriveStep(1.6, 3),
//                new DeadReckonDriveStep(0.5, 0.35, 0),
//                new ParallelStep(new IStep[]{
//                        new SerialStep(new IStep[]{
//                                new IKRobotStep(5, -10, 80, 1.8),
//                                new IKRobotStep(20, 20, 80, 0.5),
//                        }),
//                        new P2PDriveStep(3.3, 1),
//                }),
//                new P2PDriveStep(1.1, 2),
                new PoseStep(150, 150, Math.PI/2.0),
                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 6, 1),
                        new SerialStep(new IStep[] {
                                new NoOpStep(1),
                                new IKFieldStep(180, 120, 95, 3),
                                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                        })
                }),
//                new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 5, 1.5),
//                coneDrop(4),
//                coneDrop(3),
//                coneDrop(2),
//                coneDrop(1),
        };
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("ARM X", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("ARM Y", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("ARM Z", state.getValue(StateKeys.ARM_POS_Z));

    }
}
