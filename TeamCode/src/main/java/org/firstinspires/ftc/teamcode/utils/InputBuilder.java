package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.cv.ConePipeline;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.EncoderInput;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

import team.techtigers.ftc.core.inputs.LocalizerInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.steps.IStep;

/**
 * Create the inputs used in the robot
 */
public class InputBuilder {
    static HardwareManager hwManager = HardwareManager.getInstance();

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
//                        new CameraInput(new ConePipeline(), StateKeys.CONE_POSITION)
        };
    }

    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public static IInput createAutoOpInputs(IStep[] steps, CameraInput cameraInput) {
        InputSet level1 = new InputSet(push(push(getBaselevel1("red_left"), new AutoOpInput(steps)),
                cameraInput));

        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput()
        });

        return new InputSet(new IInput[]{level1, level2});
    }

    public static IInput createInputs(String config) {
        InputSet level1 = new InputSet(getBaselevel1(config));

        InputSet level2 = new InputSet(new IInput[]{
                new LocalizerInput(),
        });

        return new InputSet(new IInput[]{level1, level2});
    }

    private static IInput[] push(IInput[] array, IInput push) {
        IInput[] longer = new IInput[array.length + 1];
        System.arraycopy(array, 0, longer, 0, array.length);
        longer[array.length] = push;
        return longer;
    }
}