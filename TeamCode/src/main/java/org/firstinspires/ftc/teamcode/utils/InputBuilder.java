package org.firstinspires.ftc.teamcode.utils;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IntakeSlidesInput;
import team.techtigers.ftc.core.inputs.LocalizerInput;
import team.techtigers.ftc.core.inputs.DriverInput;
import team.techtigers.ftc.core.inputs.MotorVelocityInput;
import team.techtigers.ftc.core.inputs.VelocityInput;
import team.techtigers.ftc.core.inputs.DropperSlidesInput;
import team.techtigers.ftc.core.inputs.TimeInput;

public class InputBuilder {
    /**
     * Construct a tree-like structure for all IInputs
     *
     * @return the root node, which is an IInput
     */
    public IInput createInputs() {
        HardwareManager hwManager = HardwareManager.getInstance();
        IInput x1Encoder = new EncoderInput(StateKeys.LEFT_ENCODER_POSITION, StateKeys.LEFT_ENCODER_VELOCITY, StateKeys.LEFT_ENCODER_ACCELERATION, hwManager.getX1Encoder(), 3, 8192);
        IInput x2Encoder = new EncoderInput(StateKeys.RIGHT_ENCODER_POSITION, StateKeys.RIGHT_ENCODER_VELOCITY, StateKeys.RIGHT_ENCODER_ACCELERATION, hwManager.getX2Encoder(), 3, 8192);
        IInput yEncoder = new EncoderInput(StateKeys.BACK_ENCODER_POSITION, StateKeys.BACK_ENCODER_VELOCITY, StateKeys.BACK_ENCODER_ACCELERATION, hwManager.getYEncoder(), 3, 8192);
        IInput localizer = new LocalizerInput(41, 6);
        IInput driver = new DriverInput(hwManager.getGamepad1());
        IInput time = new TimeInput();
        IInput velocity = new VelocityInput();
        IInput acceleration = new AccelerationInput();
        IInput intakeSlides = new IntakeSlidesInput(hwManager.getGamepad1());
        IInput dropperSlides = new DropperSlidesInput(hwManager.getGamepad1());
        IInput leftIntakeSlidesState = new EncoderInput(StateKeys.INTAKE_SLIDES_LEFT_POSITION, StateKeys.INTAKE_SLIDES_LEFT_VELOCITY, StateKeys.INTAKE_SLIDES_LEFT_ACCELERATION, hwManager.getLeftHorizontalSlide());
        IInput rightIntakeSlidesState = new EncoderInput(StateKeys.INTAKE_SLIDES_RIGHT_POSITION, StateKeys.INTAKE_SLIDES_RIGHT_VELOCITY, StateKeys.INTAKE_SLIDES_RIGHT_ACCELERATION, hwManager.getRightHorizontalSlide());
        IInput leftDropperSlidesState = new EncoderInput(StateKeys.DROPPER_SLIDES_LEFT_POSITION, StateKeys.DROPPER_SLIDES_LEFT_VELOCITY, StateKeys.DROPPER_SLIDES_LEFT_ACCELERATION, hwManager.getLeftHorizontalSlide());
        IInput rightDropperSlidesState = new EncoderInput(StateKeys.DROPPER_SLIDES_RIGHT_POSITION, StateKeys.DROPPER_SLIDES_RIGHT_VELOCITY, StateKeys.DROPPER_SLIDES_RIGHT_ACCELERATION, hwManager.getRightHorizontalSlide());

        IInput leftSlide = new MotorVelocityInput(hwManager.getLeftVerticalSlide(), StateKeys.LEFT_SLIDE_SPEED);
        IInput rightSlide = new MotorVelocityInput(hwManager.getRightVerticalSlide(), StateKeys.RIGHT_SLIDE_SPEED);

        IInput level1 = new InputSet(new IInput[]{x1Encoder, x2Encoder, yEncoder, driver, dropperSlides, intakeSlides,
                time, leftSlide, rightSlide, leftIntakeSlidesState, rightIntakeSlidesState, leftDropperSlidesState, rightDropperSlidesState});
        IInput level2 = new InputSet(new IInput[]{localizer});
        IInput level3 = new InputSet(new IInput[]{velocity});
        IInput level4 = new InputSet(new IInput[]{acceleration});

        return new InputSet(new IInput[]{level1, level2, level3, level4});
    }
}

