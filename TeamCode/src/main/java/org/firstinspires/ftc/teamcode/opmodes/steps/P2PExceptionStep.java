package org.firstinspires.ftc.teamcode.opmodes.steps;


import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

/**
 * Step that runs a different serial step based on the parking spot
 */
public class P2PExceptionStep implements IStep {
    private IStep step;
    boolean isFinished;
    boolean calucatedStep;

    /**
     * Initializes the parking step
     */
    public P2PExceptionStep() {
        this.step = null;
        this.isFinished = false;
    }

    @Override
    public void init(State state) {
        try {
            System.out.println("Heading: " + state.getValue(StateKeys.ROBOT_HEADING));
            if (Math.abs(Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING))) > 50) {
                step = new SerialStep(new IStep[]{
                        new NoOpStep(0.1),
                        new IKRobotStep(0, 0, 0, 2, 1),
                        new DeadReckonDriveStep(2, 0.4, 0),
                        new NoOpStep(3),
                        new ActionStep(StateKeys.INTAKE_GOTO_POS, 1, 1),
                        new NoOpStep()
                });

            } else {
                step = new NoOpStep(0.01);
                this.isFinished = true;
            }
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }

        step.init(state);
    }

    @Override
    public void update(State state) {
        step.update(state);
    }

    @Override
    public boolean isFinished() {
        return this.isFinished;
    }
}
