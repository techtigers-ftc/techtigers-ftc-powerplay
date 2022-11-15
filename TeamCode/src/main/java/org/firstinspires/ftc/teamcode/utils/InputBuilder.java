package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.EncoderInput;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;

import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.TimeInput;

public class InputBuilder {
    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();

        InputSet level1 = new InputSet(new IInput[]{
                new TimeInput(),

                new DriverGamepadInput(),
                new ManipulatorGamepadInput(),

                new EncoderInput(StateKeys.ENCODER_X_1, hwManager.getX1Encoder()),
                new EncoderInput(StateKeys.ENCODER_X_2, hwManager.getX2Encoder()),
                new EncoderInput(StateKeys.ENCODER_Y, hwManager.getYEncoder()),
        });

        InputSet level2 = new InputSet(new IInput[]{
                new Localizer(),
        });

        return new InputSet(new IInput[]{level1, level2});
    }
}