package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "DRIVE TEST", group = "TEST")
public class DriveTestAutoOpmode extends DefaultAutoOpmode {

    private SerialStep coneDrop(int height) {
        return new SerialStep(new IStep[]{
                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, 2.8),
                        new IKRobotStep(0, 0, 0, 0.5),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                new ParallelStep(new IStep[] {
                        new SerialStep(new IStep[] {
                                new IKRobotStep(0, 0, 40, 1.2),
                                new IKFieldStep(155, 33, 75, 1),
                        }),
                        new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, height, 0.5),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
        });
    }

    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.5),
                new P2PDriveStep(1.6, 3),
                new DeadReckonDriveStep(0.5, 0.35, 0),
                new ParallelStep(new IStep[]{
                        new SerialStep(new IStep[]{
                                new IKRobotStep(5, -10, 75, 1.8),
                                new IKRobotStep(20, 20, 75, 0.5),
                        }),
                        new P2PDriveStep(3.3, 1),
                }),
                new P2PDriveStep(1.1, 2),
                new ParallelStep(new IStep[] {
                        new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 5, 0.5),
                        new SerialStep(new IStep[] {
                                new IKFieldStep(155, 33, 75, 0.5),
                                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                        })
                }),
                coneDrop(4),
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
