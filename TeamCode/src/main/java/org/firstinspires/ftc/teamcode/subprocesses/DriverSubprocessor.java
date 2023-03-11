package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.utils.DriveFactory;

import java.util.HashMap;

import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.P2PDriveAction;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.utils.Pid;

/**
 * The subprocessor controlling the drive instructions
 */
public class DriverSubprocessor implements ISubprocessor<DriveInstructions> {
    private boolean isInAutoMode;
    private final ElapsedTime timer;
    private ActionProfile profile;
    private final double[] outputValues;

    public DriverSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        profile = null;
        outputValues = new double[] {0, 0, 0};
    }

    private void startDrive(int driveIndex) throws StatePropertyNotFoundException {
        try {
            profile = DriveFactory.getDrive(driveIndex);
        } catch (ProfileCalculationException e) {
            throw new RuntimeException(e.getMessage());
        }
        outputValues[0] = 0;
        outputValues[1] = 0;
        outputValues[2] = 0;
        isInAutoMode = true;
        timer.reset();
    }

    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public DriveInstructions process(State state) throws StatePropertyNotFoundException {
        if (!isInAutoMode) {
            outputValues[0] = state.getValue(StateKeys.DRIVE_POWER_X);
            outputValues[1] = state.getValue(StateKeys.DRIVE_POWER_Y);
            outputValues[2] = state.getValue(StateKeys.TURN_POWER);

            if (state.getValue(StateKeys.START_P2P_DRIVE) != 0) {
                startDrive((int) state.getValue(StateKeys.START_P2P_DRIVE));
            }
        } else {
            HashMap<String, Double> profileState;

            if (timer.seconds() > profile.getDuration()) {
                isInAutoMode = false;
                profileState = profile.getFinalPosition();
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            outputValues[0] = profileState.containsKey("xPower") ? profileState.get("xPower") : outputValues[0];
            outputValues[1] = profileState.containsKey("yPower") ? profileState.get("yPower") : outputValues[1];
            outputValues[2] = profileState.containsKey("turnPower") ? profileState.get("turnPower") : outputValues[2];
        }

        return DriveInstructions.createPowerInstructions(outputValues);
    }
}
