package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.opmodes.steps.ParkingStep;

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
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

@Autonomous(name = "Right 1 Cone Auto", group = "TEST")
public class Right1ConeAutoOpmode extends DefaultAutoOpmode {
    @Override
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{
                new NoOpStep(0.1),
                new ParallelStep(new IStep[]{
                        new P2PDriveStep(3, 1),
                        new SerialStep(new IStep[]{
                                new IKRobotStep(20, 0, 83, 1.5), // 0.5
                                new IKRobotStep(20, -5, 83, 0.3), // 0.05
                                new IKRobotStep(20, -10, 83, 0.3), // 0.06
                                new IKRobotStep(20, -15, 83, 0.3), // 0.08
                                new IKRobotStep(20, -20, 83, 0.3), // 0.08
                                new IKRobotStep(20, -22, 83, 0.3), // 0.03
                        })
                }),
                new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0, 0.01),
                new IKFieldStep(158, 31, 83, 0.4), // 0.3
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.45),

                new ParkingStep(StateKeys.CONE_POSITION)
        };
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
        telemetry.addData("Sleeve POS:", state.getValue(StateKeys.CONE_POSITION));
    }
}