package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.steps.ParkingStep;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonTurnStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "DRIVE TEST", group = "TEST")
public class DriveTestAutoOpmode extends DefaultAutoOpmode {
    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.5),
//                new P2PDriveStep(1.6, 3),
//                new DeadReckonDriveStep(0.5, 0.35, 0),
//                new ParallelStep(new IStep[]{
//                       new ActionStep(StateKeys.DEADWHEEL_ROBOT_X, 0, 0.01),
//                       new ActionStep(StateKeys.DEADWHEEL_ROBOT_HEADING, 0, 0.01),
//                })
                new P2PDriveStep(3.1, 1),
                new NoOpStep(2),
                new P2PDriveStep(1.1, 2),
                new ParallelStep(new IStep[]{
                       new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0, 0.01),
                       new ActionStep(StateKeys.DEADWHEEL_ROBOT_HEADING, 0, 0.01),
                }),
                new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 4, 2)
        };
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
    }
}
