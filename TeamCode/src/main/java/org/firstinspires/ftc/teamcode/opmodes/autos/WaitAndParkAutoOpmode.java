package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.opmodes.steps.LeftParkingStep;
import org.firstinspires.ftc.teamcode.opmodes.steps.LowParkingStep;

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
import team.techtigers.ftc.core.opmodes.steps.PoseStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "WaitAndPark", group = "TEST")
public class WaitAndParkAutoOpmode extends DefaultAutoOpmode {

    private SerialStep coneDrop(int height) {
        return new SerialStep(new IStep[]{
                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                new ParallelStep(new IStep[] {
                        new IKRobotStep(0, 0, 0, 2),
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 2, 3),
                }),
                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                new ParallelStep(new IStep[] {
                        new SerialStep(new IStep[] {
                                new IKRobotStep(0, 0, 80, 2.0),
                                new IKFieldStep(180, 120, 80, 1),
                        }),
                        new SerialStep(new IStep[] {
                                new NoOpStep(1),
                                new ActionStep(StateKeys.INTAKE_GOTO_RECEIVE, height, 0.5),
                        })
                }),
        });
    }

    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.1),
                new PoseStep(91, 15, Math.PI/2),
                new ActionStep(StateKeys.INTAKE_GOTO_POS, 3, 1),
                new IKFieldStep(120, 60, 30, 0.5, 1),
                new NoOpStep(0.5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                new IKRobotStep(0, 0, 0, 1, 1),
                new ActionStep(StateKeys.INTAKE_GOTO_POS, 1, 0.5),
                new P2PDriveStep(1.6, 11),
                new NoOpStep(0.5),
                new P2PDriveStep(1.25, 15),
                new NoOpStep(0.5),
                new LowParkingStep(StateKeys.CONE_POSITION)

//                new LeftParkingStep(StateKeys.CONE_POSITION)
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
