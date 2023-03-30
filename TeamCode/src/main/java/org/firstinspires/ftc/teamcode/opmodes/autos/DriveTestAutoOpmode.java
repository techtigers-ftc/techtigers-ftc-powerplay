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

@Autonomous(name = "DRIVE TEST", group = "TEST")
public class DriveTestAutoOpmode extends DefaultAutoOpmode {
    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.5),
                new P2PDriveStep(1.6, 3),
                new DeadReckonDriveStep(0.5, 0.35, 0),
                new P2PDriveStep(3.3, 1),
//                new P2PDriveStep(1.1, 2),
//                new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, 5, 2),
                new IKRobotStep(0, 0, 76, 2),
                new IKFieldStep(150, 30, 75, 3)
//                new IKRobotStep(0, 0, 0, 1),
//                new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, 2.8),
//                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
//                new IKRobotStep(0, 0, 76, 2),
//                new IKRobotStep(26, 30, 76, 2),
//                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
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
