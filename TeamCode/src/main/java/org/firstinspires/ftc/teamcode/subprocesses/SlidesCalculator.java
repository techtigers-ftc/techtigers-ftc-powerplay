package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.Instructions;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;

public class SlidesCalculator implements ISubprocessor<Instructions> {
    private MotionProfile profile;
    private MotionTracker tracker;
    private boolean isRunning;
    private ElapsedTime elapsedTime;
    private Boolean brakeAtEnd;

    private final double KP = 1;
    private final double KI = 1;
    private final double KD = 1;
    private final double BRAKE_POWER = 0.25;

    public SlidesCalculator() {
       profile = null;
       tracker = null;
       isRunning = false;
       elapsedTime = new ElapsedTime();
       brakeAtEnd = false;
    }

    /**
     * Resets motion profiles for slide movement
     *
     * @param distance The distance for the motion profile
     * @param duration The duration of the motion
     * @param maxVelocity The maximum velocity that can be attained
     * @param maxAcceleration The maximum acceleration that can be attained
     * @param brake Choose whether to brake motion at end of slides movement
     */
    public void reset(double distance, double duration, double maxVelocity, double maxAcceleration,
                      boolean brake) {
        try {
            this.profile = MotionProfileBuilder.build(distance, duration, maxVelocity,
                            maxAcceleration);
        } catch (InvalidMotionProfileCalculationException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Bad values given to create motion profiles");
        }

        this.tracker = new MotionTracker(this.profile, KP, KI, KD);
        this.tracker.init();

        elapsedTime.reset();
        this.isRunning = true;
        this.brakeAtEnd = brake;
    }

    /**
     * Performs the subprocess' task every cycle
     *
     * @param state The state object used to get the slide motor velocities
     */
    public Instructions process(State state) throws StatePropertyNotFoundException{
        Instructions instructions = new Instructions();
        if (!isRunning) {
            throw new StatePropertyNotFoundException(StateKeys.ENCODER_Y);
        }

        if (elapsedTime.milliseconds() > profile.duration) {
            instructions.setValue("slidePower", 0);
            isRunning = false;
            return instructions;
        }
        HardwareManager hwManager = HardwareManager.getInstance();
        double avgSlidePosition = (hwManager.getLeftHorizontalSlide().getCurrentPosition() +
                hwManager.getRightHorizontalSlide().getCurrentPosition())/2;
        double avgSlideVelocity = (state.getValue(StateKeys.LEFT_SLIDE_SPEED) +
                state.getValue(StateKeys.RIGHT_SLIDE_SPEED)/2);
        MotionState motionState = new MotionState(avgSlideVelocity, 0, avgSlidePosition);


        instructions.setValue("slidePower", tracker.calculateOutput(motionState));
        return instructions;
    }
}