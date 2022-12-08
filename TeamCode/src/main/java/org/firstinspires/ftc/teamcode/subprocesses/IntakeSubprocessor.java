package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;

public class IntakeSubprocessor implements ISubprocessor<IntakeInstructions> {
    private MotionTracker tracker;
    private boolean isInAutoMode;

    private static final double KP = 1;
    private static final double KI = 0;
    private static final double KD = 0;
    private static final double MAX_VELOCITY = 0.5;
    private static final double MAX_ACCELERATION = 8;

    private final double SLIDE_POWER = 0.5;

    public IntakeSubprocessor() {
       tracker = null;
       isInAutoMode = false;
    }

    private void startTracker(double distance, double duration){
        try {
            MotionProfile profile = MotionProfileBuilder.build(distance, duration, MAX_VELOCITY, MAX_ACCELERATION);

            this.tracker = new MotionTracker(profile, KP, KI, KD);
            this.tracker.init();
        } catch (InvalidMotionProfileCalculationException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Bad values given to create motion profiles");
        }
    }

    /**
     * Performs the subprocess' task every cycle
     *
     * @param state The state object used to get the slide motor velocities
     */
    public IntakeInstructions process(State state) throws StatePropertyNotFoundException{
        if (!isInAutoMode) {
            if (state.getValue(StateKeys.INTAKE_GOTO_POS_1) == 0) {
                // TODO: Implement Spinner power
                return new IntakeInstructions (SLIDE_POWER, state.getValue(StateKeys.INTAKE_SLIDE_POSITION), 0);
            }
            startTracker(50, 1.5);
            isInAutoMode = true;
        }

        if (tracker.isFinished()){
            isInAutoMode = false;
            return new IntakeInstructions(0, 0, 0);
        }

        double slidePosition = state.getValue(StateKeys.RIGHT_HORIZONTAL_SLIDE_POS);
        double slideVelocity = state.getValue(StateKeys.RIGHT_HORIZONTAL_SLIDE_VELOCITY);
        MotionState currentState = new MotionState(slideVelocity, 0, slidePosition);

        // TODO: Implement Spinner power
        return new IntakeInstructions(tracker.calculateOutput(currentState), 0, 0);
    }
}