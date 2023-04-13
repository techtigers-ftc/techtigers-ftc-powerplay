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
        Pid[] TURN_PID = new Pid[]{new Pid(0, 0, 0), new Pid(0, 0, 0), new Pid(-0.85, 0, -35)};
        Pid[] PARK_PID = new Pid[]{new Pid(0.1, 0, 20), new Pid(0, 0, 0), new Pid(0, 0, 0)};

        Pose2D robotStart = new Pose2D(state.getValue(StateKeys.ROBOT_X), state.getValue(StateKeys.ROBOT_Y),
                state.getValue(StateKeys.ROBOT_HEADING));
        switch (driveIndex) {
            case 1:
                // Drive forward
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(2, robotStart, new Pose2D(91, 150, Math.PI/2), LONG_X_PID),
                }));

            case 2:
                // TURN LEFT
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.25, robotStart, new Pose2D(91, 150, Math.PI), TURN_PID),
                }));
            case 3:
                // Right strafe
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1.5, new Pose2D(16, 89, 0), new Pose2D(0, 150, 0), SHORT_Y_PID),
                }));
            case 4:
                // Left Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(30, 150, Math.PI), PARK_PID)
                }));
            case 5:
                // Middle Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(90, 150, Math.PI), PARK_PID)
                }));
            case 6:
                // Right Park
                return new ActionProfile(new SerialAction(new IAction[]{
                        new P2PDriveAction(1, robotStart, new Pose2D(150, 150, Math.PI), PARK_PID)
                }));
            default:
                return new ActionProfile(new SerialAction(new IAction[]{
                }));
        }
    }
}
