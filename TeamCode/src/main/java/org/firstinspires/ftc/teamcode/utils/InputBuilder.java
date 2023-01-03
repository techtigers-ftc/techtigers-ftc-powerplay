package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.inputs.CameraInput;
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

/**
 * Create the inputs used in the robot
 */
public class InputBuilder {
    static HardwareManager hwManager = HardwareManager.getInstance();

    /**
     * Returns the first level of the inputs to the robot
     * @param config The side the robot is on. Either left or right.
     * @return An array of inputs that represent the first level of inputs
     */
    public static IInput[] getBaselevel1(String config) {
        return new IInput[]{
                        new TimeInput(),

                        new DriverGamepadInput(),
                        new ManipulatorGamepadInput(config),

                        new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder()),
                        new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder()),
                        new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder()),

                        new EncoderInput(StateKeys.RIGHT_HORIZONTAL_SLIDE_POS, hwManager.getRightHorizontalSlide())
                                .captureVelocity(StateKeys.RIGHT_HORIZONTAL_SLIDE_VELOCITY)
                                .captureAcceleration(StateKeys.RIGHT_HORIZONTAL_SLIDE_ACCELERATION),
        };
    }

    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public static IInput createAutoOpInputs(IStep[] steps, CameraInput cameraInput, String config) {
        InputSet level1 = new InputSet(push(push(getBaselevel1(config), new AutoOpInput(steps)),
                cameraInput));

        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput()
        });

        return new InputSet(new IInput[]{level1, level2});
    }

    /**
     * Creates an InputSet with all inputs for the robot to use
     * @param config The side the robot is on. Either left or right.
     * @return An InputSet with all inputs necessary
     */
    public static IInput createInputs(String config) {
        InputSet level1 = new InputSet(getBaselevel1(config));

        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput(),
        });

        return new InputSet(new IInput[]{level1, level2});
    }

    /**
     * Extends the length of an array with another IInput
     * @param array The original array
     * @param push The input to be added
     * @return The new array with the additional input
     */
    private static IInput[] push(IInput[] array, IInput push) {
        IInput[] longer = new IInput[array.length + 1];
        System.arraycopy(array, 0, longer, 0, array.length);
        longer[array.length] = push;
        return longer;
    }
}