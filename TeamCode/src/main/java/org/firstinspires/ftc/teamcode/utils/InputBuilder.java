package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.EncoderInput;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;

import team.techtigers.ftc.core.inputs.LocalizerInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.steps.IStep;

public class InputBuilder {

    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public static IInput createInputs(IStep[] steps) {
        HardwareManager hwManager = HardwareManager.getInstance();

        InputSet level1 = new InputSet(new IInput[]{
                new TimeInput(),

                new DriverGamepadInput(),
                new ManipulatorGamepadInput(),

                new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder()),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder()),
                new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder()),

                new EncoderInput(StateKeys.RIGHT_HORIZONTAL_SLIDE_POS, hwManager.getRightHorizontalSlide())
                            .captureVelocity(StateKeys.RIGHT_HORIZONTAL_SLIDE_VELOCITY)
                            .captureAcceleration(StateKeys.RIGHT_HORIZONTAL_SLIDE_ACCELERATION),
                new AutoOpInput(steps)
            });
        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput(),
        });

        return new InputSet(new IInput[]{level1, level2});
    }

    public static IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();
        InputSet level1 = new InputSet(new IInput[]{
                new TimeInput(),

                new DriverGamepadInput(),
                new ManipulatorGamepadInput(),

                new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder()),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder()),
                new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder()),

                new EncoderInput(StateKeys.RIGHT_HORIZONTAL_SLIDE_POS, hwManager.getRightHorizontalSlide())
                        .captureVelocity(StateKeys.RIGHT_HORIZONTAL_SLIDE_VELOCITY)
                        .captureAcceleration(StateKeys.RIGHT_HORIZONTAL_SLIDE_ACCELERATION),
            });

        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput(),
        });

        return new InputSet(new IInput[]{level1, level2});
    }
}