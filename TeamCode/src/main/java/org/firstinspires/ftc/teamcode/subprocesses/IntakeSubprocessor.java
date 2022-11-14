package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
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
            // TODO: Implement Statekey to start auto mode
            if (state.getValue(StateKeys.A_BUTTON_PRESSED) == 0) {
                // TODO: Implement Spinner power
                return new IntakeInstructions (state.getValue(StateKeys.SLIDE_POWER), 0);
            }
            startTracker(0.5, 1.5);
            isInAutoMode = true;
        }

        if (tracker.isFinished()){
            isInAutoMode = false;
            return new IntakeInstructions(0, 0);
        }

        // TODO: Create and use inputs from state
        HardwareManager hwManager = HardwareManager.getInstance();
        // Convert to meters
        double slidePosition = hwManager.getRightHorizontalSlide().getCurrentPosition() / 4724.0;

        // TODO: Create input to calculate motor velocity in m/s
        double slideVelocity = state.getValue(StateKeys.RIGHT_SLIDE_SPEED) * 1000;

        MotionState currentState = new MotionState(slideVelocity, 0, slidePosition);

        // TODO: Implement Spinner power
        return new IntakeInstructions(tracker.calculateOutput(currentState), 0);
    }
}