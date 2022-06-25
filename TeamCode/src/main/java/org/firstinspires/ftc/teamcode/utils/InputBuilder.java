package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Gamepad2Input;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.Gamepad1Input;

public class InputBuilder {
    public InputBuilder() {}

    /**
     * Construct a tree-like structure for all IInputs
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();

        IInput X1Encoder = new EncoderInput("x1", hwManager.getX1Encoder());
        IInput X2Encoder = new EncoderInput("x2", hwManager.getX2Encoder());
        IInput YEncoder = new EncoderInput("y", hwManager.getYEncoder());
        IInput Localizer = new Localizer();
        IInput Gamepad1 = new Gamepad1Input(hwManager.getGamepad1());
        IInput Gamepad2 = new Gamepad2Input(hwManager.getGamepad2());

        IInput level1 = new InputSet(new IInput[]{X1Encoder, X2Encoder, YEncoder, Gamepad1, Gamepad2});
        IInput level2 = new InputSet(new IInput[]{Localizer});

        IInput root = new InputSet(new IInput[]{level1, level2});
        return root;
    }
}
