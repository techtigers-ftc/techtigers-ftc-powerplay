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
     * The change in the left encoder (X1)
     */
    DELTA_LEFT_DIST,

    /**
     * The change in the right encoder (X2)
     */
    DELTA_RIGHT_DIST,

    /**
     * The change in the back encoder (Y)
     */
    DELTA_BACK_DIST,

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
     * The position of the right intake slide
     */
    RIGHT_HORIZONTAL_SLIDE_POS,
    /**
     * The velocity of the right intake slide
     */
    RIGHT_HORIZONTAL_SLIDE_VELOCITY,
    /**
     * The acceleration of the right intake slide
     */
    RIGHT_HORIZONTAL_SLIDE_ACCELERATION,

    /**
     * The power given to the intake slides.
     */
    INTAKE_SLIDE_POWER,

    /**
     * If the intake should go to position 1
     */
    INTAKE_GOTO_POS_1,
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
     * Current position of the intake servo
     */
    INTAKE_SERVO_POSITION,
    /**
     * True when A button pressed
     */
    A_BUTTON_PRESSED,
    /**
     * True when X button pressed
     */
    X_BUTTON_PRESSED,
    /**
     * True when Y button pressed
     */
    Y_BUTTON_PRESSED,
    /**
     * True when B button pressed
     */
    B_BUTTON_PRESSED,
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

    TEST_ARTICULATION;
}