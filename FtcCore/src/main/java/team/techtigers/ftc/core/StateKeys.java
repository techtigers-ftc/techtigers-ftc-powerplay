package team.techtigers.ftc.core;

/**
 * Enumeration of all possible keys stored in state.
 */
public enum StateKeys {
    /**
     * X-Coordinate of Robot
     */
    ROBOT_X,
    /**
     * Y-Coordinate of Robot
     */
    ROBOT_Y,
    /**
     * Orientation of Robot
     */
    ROBOT_HEADING,
    /**
     * Reading of X-Value Encoder 1 (Left)
     */
    ENCODER_X_1,

    /**
     * Reading of X-Value Encoder 2 (Right)
     */
    ENCODER_X_2,
    /**
     * Reading of Y-Value Encoder
     */
    ENCODER_Y,

    /**
     * Drive Power in X-Direction
     */
    DRIVE_POWER_X,

    /**
     * Drive Power in Y-Direction
     */
    DRIVE_POWER_Y,

    /**
     * Turn Power
     */
    TURN_POWER,

    /**
     * The position of the left encoder (X1)
     */
    LEFT_ENCODER_POSITION,

    /**
     * The velocity of the left encoder (X1)
     */
    LEFT_ENCODER_VELOCITY,

    /**
     * The acceleration of the left encoder (X1)
     */
    LEFT_ENCODER_ACCELERATION,

    /**
     * The position of the right encoder (X2)
     */
    RIGHT_ENCODER_POSITION,

    /**
     * The velocity of the right encoder (X2)
     */
    RIGHT_ENCODER_VELOCITY,

    /**
     * The acceleration of the right encoder (X2)
     */
    RIGHT_ENCODER_ACCELERATION,

    /**
     * The position of the back encoder (Y)
     */
    BACK_ENCODER_POSITION,

    /**
     * The velocity of the back encoder (Y)
     */
    BACK_ENCODER_VELOCITY,

    /**
     * The acceleration of the left encoder (Y)
     */
    BACK_ENCODER_ACCELERATION,

    /**
     * The power given to the dropper rotation servo
     */
    DROPPER_ROTATION,

    /**
     * The power given to the dropper extension servo
     */
    DROPPER_EXTENSION,

    /**
     * The power given to the dropper claw servo
     */
    DROPPER_CLAW,

    /**
     * The speed of the robot
     */
    ROBOT_SPEED,

    /**
     * The X-component of the acceleration of the robot
     */
    ROBOT_ACCELERATION_X,

    /**
     * The Y-component of the acceleration of the robot
     */
    ROBOT_ACCELERATION_Y,

    /**
     * The elapsed time since the start of the run
     */
    TIME,

    /**
     * The X of the velocity of the robot
     */
    VELOCITY_X,

    /**
     * The Y of the velocity of the robot
     */
    VELOCITY_Y,
    /**
     * The power given to the vertical slides
     */
    SLIDE_POWER,

    /**
     * The speed of the left slide
     */
    LEFT_SLIDE_SPEED,

    /**
     * The speed of the right slide
     */
    RIGHT_SLIDE_SPEED,
    /**
     * The power given to the intake slides.
     */

    INTAKE_SLIDE_POWER,
    /**
     * Slide KP used for tuning
     */
    DEBUG_SLIDE_KP,
    /**
     * Slide KI used for tuning
     */
    DEBUG_SLIDE_KI,
    /**
     * Slide KD used for tuning
     */
    DEBUG_SLIDE_KD,
    /**
     * Tells whether the slide motion profile should run or stop
     */
    DEBUG_SLIDE_RUN,
    /**
     * Tells whether the slide motion profile should pause or play
     */
    DEBUG_SLIDE_PAUSE,
    /**
     * Intake Slide KP used for tuning
     */
    DEBUG_INTAKE_SLIDE_KP,
    /**
     * Intake Slide KI used for tuning
     */
    DEBUG_INTAKE_SLIDE_KI,
    /**
     * Intake Slide KD used for tuning
     */
    DEBUG_INTAKE_SLIDE_KD,
    /**
     * Tells whether the intake slide motion profile should run or stop
     */
    DEBUG_INTAKE_SLIDE_RUN,
    /**
     * Tells whether the slide motion profile should pause or play
     */
    DEBUG_INTAKE_SLIDE_PAUSE,

    /**
     * Position of the right dropper slides
     */
    DROPPER_SLIDES_RIGHT_POSITION,

    /**
     * Velocity of the right dropper slides
     */
    DROPPER_SLIDES_RIGHT_VELOCITY,

    /**
     * Acceleration of the right dropper slides
     */
    DROPPER_SLIDES_RIGHT_ACCELERATION,

    /**
     * Position of the left dropper slides
     */
    DROPPER_SLIDES_LEFT_POSITION,

    /**
     * Velocity of the left dropper slides
     */
    DROPPER_SLIDES_LEFT_VELOCITY,

    /**
     * Acceleration of the left dropper slides
     */
    DROPPER_SLIDES_LEFT_ACCELERATION,

    /**
     * Position of the right intake slides
     */
    INTAKE_SLIDES_RIGHT_POSITION,

    /**
     * Velocity of the right intake slides
     */
    INTAKE_SLIDES_RIGHT_VELOCITY,

    /**
     * Acceleration of the right intake slides
     */
    INTAKE_SLIDES_RIGHT_ACCELERATION,

    /**
     * Position of the left intake slides
     */
    INTAKE_SLIDES_LEFT_POSITION,

    /**
     * Velocity of the left intake slides
     */
    INTAKE_SLIDES_LEFT_VELOCITY,

    /**
     * Acceleration of the left intake slides
     */
    INTAKE_SLIDES_LEFT_ACCELERATION,
}