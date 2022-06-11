package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;

public class InputBuilder {
    public InputBuilder() {

    }

    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();
        IInput X1Encoder = new EncoderInput("x1", hwManager.getX1Encoder());
        IInput X2Encoder = new EncoderInput("x2", hwManager.getX2Encoder());
        IInput YEncoder = new EncoderInput("y", hwManager.getX2Encoder());
        IInput XPosition = new Localizer();
        IInput YPosition = new Localizer();
        IInput Theta = new Localizer();
        IInput level1 = new InputSet(new IInput[]{X1Encoder, X2Encoder, YEncoder});
        IInput level2 = new InputSet(new IInput[]{XPosition, YPosition, Theta});
        IInput root = new InputSet(new IInput[]{level1, level2});
        return root;
    }
}
