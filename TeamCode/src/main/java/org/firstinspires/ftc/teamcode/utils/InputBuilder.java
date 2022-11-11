package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.ButtonInput;
import team.techtigers.ftc.core.inputs.DropperInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IntakeSlidesInput;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.DriverInput;
import team.techtigers.ftc.core.inputs.MotorVelocityInput;
import team.techtigers.ftc.core.inputs.VelocityInput;
import team.techtigers.ftc.core.inputs.SlidesInput;
import team.techtigers.ftc.core.inputs.TimeInput;

public class InputBuilder {
    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();
        IInput x1Encoder = new EncoderInput(StateKeys.DELTA_LEFT_DIST, hwManager.getX1Encoder(), 3, 8192);
        IInput x2Encoder = new EncoderInput(StateKeys.DELTA_RIGHT_DIST, hwManager.getX2Encoder(), 3, 8192);
        IInput yEncoder = new EncoderInput(StateKeys.DELTA_BACK_DIST, hwManager.getYEncoder(), 3, 8192);
        IInput localizer = new Localizer(41, 6);
        IInput driver = new DriverInput(hwManager.getGamepad1());
        IInput time = new TimeInput();
        IInput velocity = new VelocityInput();
        IInput intakeSlides = new IntakeSlidesInput(hwManager.getGamepad1());
        IInput acceleration = new AccelerationInput();
        IInput slides = new SlidesInput(HardwareManager.getInstance().getGamepad1());
        IInput dropper = new DropperInput(HardwareManager.getInstance().getGamepad1());
        IInput buttonInput = new ButtonInput(hwManager.getGamepad1());
        IInput slides = new SlidesInput(hwManager.getGamepad1());

        IInput leftSlide = new MotorVelocityInput(hwManager.getLeftHorizontalSlide(), StateKeys.LEFT_SLIDE_SPEED);
        IInput rightSlide = new MotorVelocityInput(hwManager.getRightHorizontalSlide(), StateKeys.RIGHT_SLIDE_SPEED);

        IInput level1 = new InputSet(new IInput[]{x1Encoder, x2Encoder, yEncoder, driver, slides,
                time, leftSlide, rightSlide, buttonInput});

        IInput level2 = new InputSet(new IInput[]{localizer});
        IInput level3 = new InputSet(new IInput[]{velocity});
        IInput level4 = new InputSet(new IInput[]{acceleration});

        return new InputSet(new IInput[]{level1, level2, level3, level4});
    }
}