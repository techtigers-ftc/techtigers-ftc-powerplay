package team.techtigers.ftc.core.motion;

import java.util.HashMap;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.utils.Pid;

/**
 * Class to move a certain distance in the X and/or Y directions using PIDs and Localization
 */
public class P2PDriveAction implements IAction {
    double initialTime, duration, currTime;
    MotionProfile xProfile, yProfile;
    MotionTracker xTracker, yTracker;
    Pose2D start, target;
    Pid headingPid;

    /**
     * Construct a P2PDriveStep robot centric
     *
     * @param duration The duration
     * @param start    The starting position of the robot
     * @param target   The target position of the robot
     * @param pids     The pids for the motion profiles. An array with x first, then y, then heading
     * @throws ProfileCalculationException Thrown when a calculation error happens in the IK profiles
     */
    public P2PDriveAction(double duration, Pose2D start, Pose2D target, Pid[] pids) throws ProfileCalculationException {
        this.duration = duration;
        this.start = start;
        this.target = target;

        // rotate to account for heading
        double dFx = target.x - start.x;
        double dFy = target.y - start.y;
        double dRx = dFx * Math.cos(-target.orientation) - dFy * Math.sin(-target.orientation);
        double dRy = dFx * Math.sin(-target.orientation) + dFy *Math.cos(-target.orientation);

        this.xProfile = MotionProfileBuilder.build(dRx, duration, 80, 999999999);
        this.yProfile = MotionProfileBuilder.build(dRy, duration, 80, 999999999);
        this.xTracker = new MotionTracker(xProfile, pids[0]);
        this.yTracker = new MotionTracker(yProfile, pids[1]);
        this.headingPid = pids[2];

        State state = State.getInstance();
        xTracker.init();
        yTracker.init();
        try {
            this.initialTime = state.getValue(StateKeys.TIME);
        } catch (Exception e) {
            throw new RuntimeException("Time Problem: " + e.getMessage());
        }

        this.currTime = 0;
    }

    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        try {
            State state = State.getInstance();
            this.currTime = state.getValue(StateKeys.TIME);
            if (this.currTime < (this.initialTime + this.duration)) {
                double xPower = this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X) - start.x));
                double yPower = this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y) - start.y));
                double turnPower = this.headingPid.calculateOutput(target.orientation - state.getValue(StateKeys.ROBOT_HEADING));

                System.out.println("Powers: " + xPower + ", " + yPower + ", " + turnPower);

                outputPowers.put("xPower", xPower);
                outputPowers.put("yPower", yPower);
                outputPowers.put("turnPower", turnPower);
            } else {
                outputPowers.put("xPower", 0.0);
                outputPowers.put("yPower", 0.0);
                outputPowers.put("turnPower", 0.0);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {
        outputPowers.put("xPower", 0.0);
        outputPowers.put("yPower", 0.0);
        outputPowers.put("turnPower", 0.0);
    }
}