package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;

public class InputBuilder {
    public InputBuilder() {}

    /**
     * Construct a tree-like structure for all IInputs
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();

        IInput X1Encoder = new EncoderInput(StateKeys.ENCODER_X_1, hwManager.getX1Encoder(),3,8192);
        IInput X2Encoder = new EncoderInput(StateKeys.ENCODER_X_2, hwManager.getX2Encoder(),3,8192);
        IInput YEncoder = new EncoderInput(StateKeys.ENCODER_Y, hwManager.getYEncoder(),3,8192);
        IInput Localizer = new Localizer(41,6);

        IInput level1 = new InputSet(new IInput[]{X1Encoder, X2Encoder, YEncoder});
        IInput level2 = new InputSet(new IInput[]{Localizer});

        IInput root = new InputSet(new IInput[]{level1, level2});

        return root;
    }
}
