package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.DropperInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;
import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.ArticulationProfileBuilder;

public class DropperSubprocessor implements ISubprocessor<DropperInstructions> {
    private ArticulationProfileBuilder profileBuilder;
    private boolean isActionRunning;
    private ElapsedTime timer;
    private ArticulationProfile profile;
    private HashMap<String, Double> outputPowers;

    public DropperSubprocessor() throws ArticulationProfileBuilderException {
        profileBuilder = new ArticulationProfileBuilder();
        isActionRunning = false;
        ElapsedTime timer = new ElapsedTime();
        profile = profileBuilder.getProfile("test");
        outputPowers = profile.getOutputPowers(0);
    }

    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public DropperInstructions process(State state) throws StatePropertyNotFoundException {
        if (state.getValue(StateKeys.TEST_ARTICULATION) == 1 && !isActionRunning){
            isActionRunning = true;
            timer.reset();
        }
        if (isActionRunning){
            outputPowers = profile.getOutputPowers(timer.milliseconds());
        }
        if (timer.milliseconds() > profile.getDuration()){
            isActionRunning = false;
        }

        return new DropperInstructions(
                outputPowers.get("rotation"),
                outputPowers.get("base"),
                outputPowers.get("joint"),
                outputPowers.get("claw"), 0);
    }
}
