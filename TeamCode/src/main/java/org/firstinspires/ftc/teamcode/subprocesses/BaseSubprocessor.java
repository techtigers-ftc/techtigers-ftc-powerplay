package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.HashMap;

import team.techtigers.ftc.core.IInstructions;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.processors.ISubprocessor;

public abstract class BaseSubprocessor<T> implements ISubprocessor<T> {
    protected ActionProfile profile;
    protected ElapsedTime timer;
    protected double[] outputValues;

    /**
     * Will check for commands from the gamepads, and set the necessary values
     *
     * @param state The state of the robot
     */
    protected abstract void checkCommands(State state) throws StatePropertyNotFoundException;

    /**
     * Sets the values the profile outputs into the outputValues array
     *
     * @param profileState The output of the profile
     */
    protected abstract void setProfileValues(HashMap<String, Double> profileState);

    /**
     * Will set bounds and adjust given values, then create the final instructions to return
     */
    protected abstract T getInstructions();

    /**
     * @return true if a cancel is enabled, false otherwise
     */
    protected abstract boolean cancel(State state) throws StatePropertyNotFoundException;

    @Override
    public T process(State state) throws StatePropertyNotFoundException {
        if (profile == null) {
            checkCommands(state);
        } else {
            HashMap<String, Double> profileState;

            System.out.println("PROFILE RUNNING");
            if (timer.seconds() > profile.getDuration() || cancel(state)) {
                System.out.println("PROFILE STOPPING");
                profileState = profile.getFinalPosition();
                profile = null;
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            setProfileValues(profileState);
        }
        System.out.println(profile);

        return getInstructions();
    }
}
