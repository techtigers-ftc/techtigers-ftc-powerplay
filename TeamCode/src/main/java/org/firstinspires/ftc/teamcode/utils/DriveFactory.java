package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.NothingAction;
import team.techtigers.ftc.core.motion.P2PDriveAction;
import team.techtigers.ftc.core.motion.SerialAction;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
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
        Pid[] LONG_X_PID = new Pid[]{new Pid(0.03, 0, 0), new Pid(0, 0, 0), new Pid(0, 0, 0)};
        Pid[] SHORT_Y_PID = new Pid[]{new Pid(0, 0, 0), new Pid(-0.1, -25, 0), new Pid(0, 0, 0)};
        Pid[] TURN_PID = new Pid[]{new Pid(0, 0, 0), new Pid(0, 0, 0), new Pid(-0.75, 0, -35)};
        Pid[] PARK_PID = new Pid[]{new Pid(0.03, 0, 80), new Pid(0, 0, 0), new Pid(0, 0, 0)};

        double yLength = 153;

        Pose2D robotStart = new Pose2D(state.getValue(StateKeys.ROBOT_X), state.getValue(StateKeys.ROBOT_Y),
                state.getValue(StateKeys.ROBOT_HEADING));
        switch (driveIndex) {
            case 1:
                // Drive forward (LEFT)
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(2, robotStart, new Pose2D(91, yLength, Math.PI/2), LONG_X_PID),
                }));
            case 2:
                // TURN LEFT
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(91, yLength, Math.toRadians(185)), TURN_PID),
                }));
            case 3:
                // DRIVE FORWARD (RIGHT)
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(2, robotStart, new Pose2D(267.5, yLength, Math.PI/2), LONG_X_PID),
                }));
            case 4:
                // TURN RIGHT
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(267.5, yLength, 0), TURN_PID),
                }));
            case 5:
                // Left Park 1
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(30, yLength, Math.PI), PARK_PID)
                }));
            case 6:
                // Left Park 2
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(100, yLength, Math.PI), PARK_PID)
                }));
            case 7:
                // Left Park 3
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(165, yLength, Math.PI), PARK_PID)
                }));
            case 8:
                // Right Park 1
                return new ActionProfile(new SerialAction(new IAction[]{
//                        new P2PDriveAction(1, robotStart, new Pose2D(30, 148, Math.PI), PARK_PID)
                }));
            case 9:
                // Right Park 2
                return new ActionProfile(new SerialAction(new IAction[]{
//                        new P2PDriveAction(1, robotStart, new Pose2D(100, 148, Math.PI), PARK_PID)
                }));
            case 10:
                // Right Park 3
                return new ActionProfile(new SerialAction(new IAction[]{
//                        new P2PDriveAction(1, robotStart, new Pose2D(165, 148, Math.PI), PARK_PID)
                }));
            case 11:
                // Drive forward (LEFT) LOW
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(2, robotStart, new Pose2D(91, 80, Math.PI/2), LONG_X_PID),
                }));
            case 12:
                // Low Park 1
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(30, 80, Math.PI), PARK_PID)
                }));
            case 13:
                // Low Park 2
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(100, 80, Math.PI), PARK_PID)
                }));
            case 14:
                // Low Park 3
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(155, 80, Math.PI), PARK_PID)
                }));
            case 15:
                // TURN LEFT LOW
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(91, 80, Math.PI), TURN_PID),
                }));
            default:
                return new ActionProfile(new SerialAction(new IAction[]{
                }));
        }
    }
}
