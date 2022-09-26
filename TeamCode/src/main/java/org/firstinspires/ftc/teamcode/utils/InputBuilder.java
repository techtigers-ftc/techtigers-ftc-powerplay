package org.firstinspires.ftc.teamcode.utils;
import org.checkerframework.checker.units.qual.Speed;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Gamepad2Input;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.Gamepad1Input;
import team.techtigers.ftc.core.inputs.SpeedInput;
import team.techtigers.ftc.core.inputs.TimeInput;

public class InputBuilder {
    public InputBuilder() {}

    /**
     * Construct a tree-like structure for all IInputs
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();
        IInput x1Encoder = new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder(),3,8192);
        IInput x2Encoder = new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder(),3,8192);
        IInput yEncoder = new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder(),3,8192);
        IInput localizer = new Localizer(41,6);
        IInput gamepad1 = new Gamepad1Input(hwManager.getGamepad1());
        IInput gamepad2 = new Gamepad2Input(hwManager.getGamepad2());
        IInput time = new TimeInput();
        // adjust time_between_readings below to correct value
        IInput speed = new SpeedInput();
        IInput acceleration = new AccelerationInput();

        IInput level1 = new InputSet(new IInput[]{x1Encoder, x2Encoder, yEncoder, gamepad1, gamepad2, time});
        IInput level2 = new InputSet(new IInput[]{localizer});
        IInput level3 = new InputSet(new IInput[]{speed});
        IInput level4 = new InputSet(new IInput[]{acceleration});

        IInput root = new InputSet(new IInput[]{level1, level2, level3, level4});
        return root;
    }
}
