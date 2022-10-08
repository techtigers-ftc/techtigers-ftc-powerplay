package org.firstinspires.ftc.teamcode.utils;

import java.util.HashMap;
import java.util.Map;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.DriverInput;
import team.techtigers.ftc.core.inputs.PlaybackState;
import team.techtigers.ftc.core.inputs.ReplayInput;
import team.techtigers.ftc.core.inputs.SpeedInput;
import team.techtigers.ftc.core.inputs.TimeInput;

public class InputBuilder {
    public InputBuilder() {
    }
    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {

        PlaybackState[] states = new PlaybackState[]{
            new PlaybackState(  new HashMap<StateKeys, Double>() {{
                put(StateKeys.DRIVE_POWER_Y, 1.0);
            }}, 1),

            new PlaybackState(  new HashMap<StateKeys, Double>() {{
                put(StateKeys.DRIVE_POWER_Y, -1.0);
            }}, 1)

        };
        HardwareManager hwManager = HardwareManager.getInstance();
        IInput x1Encoder = new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder(), 3, 8192);
        IInput x2Encoder = new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder(), 3, 8192);
        IInput yEncoder = new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder(), 3, 8192);
        IInput localizer = new Localizer(41, 6);


        IInput gamepad1 = new DriverInput(hwManager.getGamepad1());
        IInput time = new TimeInput();
        IInput speed = new SpeedInput();
        IInput acceleration = new AccelerationInput();

        IInput replayInput = new ReplayInput(states);

        IInput level1 = new InputSet(new IInput[]{x1Encoder, x2Encoder, yEncoder, gamepad1, time});
        IInput level2 = new InputSet(new IInput[]{localizer});
        IInput level3 = new InputSet(new IInput[]{speed});
        IInput level4 = new InputSet(new IInput[]{acceleration});
        IInput level5 = new InputSet(new IInput[]{replayInput});

        IInput root = new InputSet(new IInput[]{level1, level2, level3, level4, level5});
        return root;
    }
}