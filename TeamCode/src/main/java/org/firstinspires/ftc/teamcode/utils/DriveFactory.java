package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.P2PDriveAction;
import team.techtigers.ftc.core.motion.SerialAction;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.utils.Pid;

/**
 * Class containing all pre-programmed drives for the robot
 */
public class DriveFactory {
    /**
     * @param driveIndex The index of the selected drive
     * @return An ActionProfile with a drive sequence
     * @throws StatePropertyNotFoundException when a state property isn't found
     * @throws ProfileCalculationException    when a profile calculation breaks
     */
    public static ActionProfile getDrive(int driveIndex) throws StatePropertyNotFoundException, ProfileCalculationException {
        State state = State.getInstance();
        Pid[] LONG_X_PID = new Pid[]{new Pid(0.02, 3.5, 2), new Pid(0, 0, 0), new Pid(0, 0, 0)};
        Pid[] SHORT_Y_PID = new Pid[]{new Pid(0, 0, 0), new Pid(0.1, 25, 0), new Pid(0.5, 0, 0)};
        Pid[] TURN_PID = new Pid[]{new Pid(0, 0, 0), new Pid(0, 0, 0), new Pid(-0.3, -300, -53)}; // -0.3, -300, -100

        Pose2D robotStart = new Pose2D(state.getValue(StateKeys.ROBOT_X), state.getValue(StateKeys.ROBOT_Y),
                state.getValue(StateKeys.ROBOT_HEADING));
        switch (driveIndex) {
            case 1:
                // Drive forward
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(3, new Pose2D(0, 0, 0), new Pose2D(130, 0, 0), LONG_X_PID),
                }));
            case 2:
                // TURN LEFT
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, new Pose2D(130, 0, 0), new Pose2D(130, 0, Math.PI/2), TURN_PID),
                }));
            case 3:
                // Right strafe
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.5, new Pose2D(0, 0, 0), new Pose2D(0, 60, 0), SHORT_Y_PID),
                }));
            case 4:
                // Left Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(124, 60, 0), SHORT_Y_PID)
                }));
            case 5:
                // Middle Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(124, 0, 0), SHORT_Y_PID)
                }));
            case 6:
                // Right Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(124, -60, 0), SHORT_Y_PID)
                }));
            default:
                return new ActionProfile(new SerialAction(new IAction[]{
                }));
        }
    }
}
