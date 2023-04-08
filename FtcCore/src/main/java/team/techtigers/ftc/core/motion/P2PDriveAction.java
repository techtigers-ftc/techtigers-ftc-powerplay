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
        Pose2D newVector = rotateFieldToRobot(dFx, dFy, start.orientation);
        System.out.println("Field Vector: " + dFx + ", " + dFy);
        System.out.println("Robot Vector: " + newVector.x + ", " + newVector.y);

        this.xProfile = MotionProfileBuilder.build(newVector.x, duration, 80, 999999999);
        this.yProfile = MotionProfileBuilder.build(newVector.y, duration, 80, 999999999);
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
                double dFx = state.getValue(StateKeys.ROBOT_X) - start.x;
                double dFy = state.getValue(StateKeys.ROBOT_Y) - start.y;
                Pose2D newVector = rotateFieldToRobot(dFx, dFy, state.getValue(StateKeys.ROBOT_HEADING));

                double xPower = -this.xTracker.calculateOutput(
                        new MotionState(0, 0, newVector.x));
                double yPower = this.yTracker.calculateOutput(
                        new MotionState(0, 0, newVector.y));
                double turnPower = this.headingPid.calculateOutput(
                        target.orientation - state.getValue(StateKeys.ROBOT_HEADING));

                System.out.println("P2P Delta: " + dFx + ", " + dFy);
                System.out.println("P2P Vector: " + newVector.x + ", " + newVector.y);
                System.out.println("P2P Powers: " + xPower + ", " + yPower + ", " + turnPower);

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

    private Pose2D rotateFieldToRobot(double dFx, double dFy, double orientation) {
        double dRx = dFx * Math.cos(-orientation) - dFy * Math.sin(-orientation);
        double dRy = dFx * Math.sin(-orientation) + dFy * Math.cos(-orientation);
        return new Pose2D(dRx, dRy, 0);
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