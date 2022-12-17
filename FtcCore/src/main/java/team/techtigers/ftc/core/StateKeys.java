package team.techtigers.ftc.core;

/**
 * Enumeration of all possible keys stored in state.
 */
public enum StateKeys {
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
     * The power given to the dropper rotation servo
     */
    DROPPER_ROTATION,

    /**
     * The power given to the dropper base servos
     */
    DROPPER_BASE,

    /**
     * The power given to the dropper joint servo
     */
    DROPPER_JOINT,

    /**
     * The power given to the dropper claw servo
     */
    DROPPER_CLAW,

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
     * The position of the right arm slide
     */
    RIGHT_ARM_SLIDE_POS,

    /**
     * The velocity of the right arm slide
     */
    RIGHT_ARM_SLIDE_VELOCITY,

    /**
     * The acceleration of the right arm slide
     */
    RIGHT_ARM_SLIDE_ACCELERATION,

    /**
     * The power given to the intake slides.
     */
    INTAKE_SLIDE_POWER,

    /**
     * The target position given to the intake slides.
     */
    INTAKE_SLIDE_POSITION,

    /**
     * The power given to the spinner servos
     */
    INTAKE_SPINNER_POWER,

    /**
     * The power given to the arm slides.
     */
    ARM_SLIDE_POWER,

    /**
     * The target position change given to the arm slides.
     */
    ARM_SLIDE_POSITION_CHANGE,

    /**
     * If the intake should go to the position to transfer the cone to the arm (Fully retracted)
     */
    INTAKE_GOTO_TRANSFER,

    /**
     * If the intake should go to the position to receive cones (Fully extended)
     */
    INTAKE_GOTO_RECEIVE,

    /**
     * If the arm should go to receive position
     */
    ARM_GOTO_POS_RECEIVE,

    /**
     * Drops the element on the bottom right high pole (Config 1)
     */
    ARM_GOTO_BOTTOM_RIGHT_HIGH,

    /**
     * Drops the element on the top left high pole (Config 1)
     */
    ARM_GOTO_TOP_LEFT_HIGH,

    /**
     * Drops the element on the top right medium pole (Config 1)
     */
    ARM_GOTO_TOP_RIGHT_MEDIUM,

     /**
     * Drops the element on the top right high pole (Config 2)
     */
    ARM_GOTO_TOP_RIGHT_HIGH,

     /**
     * Drops the element on the bottom left high pole (Config 2)
     */
    ARM_GOTO_BOTTOM_LEFT_HIGH,

    /**
     * Drops the element on the top left medium pole (Config 2)
     */
    ARM_GOTO_TOP_LEFT_MEDIUM,

    /**
     * User controlled rotation servo position
     */
    ARM_ROTATION_POS,

    /**
     * User controlled base servos position
     */
    ARM_BASE_POS,

    /**
     * User controlled joint servo position
     */
    ARM_JOINT_POS,

    /**
     * Makes the claw open
     */
    ARM_CLAW_OPEN,

    /**
     * Makes the claw close
     */
    ARM_CLAW_CLOSE,

    /**
     * Makes the claw flex
     */
    ARM_CLAW_FLEX,
    /**
     * Heading of the robot according to the IMU
     */
    IMU_ROBOT_HEADING,

    AUTO_LEFT_POSITION,

    AUTO_RIGHT_POSITION,

    /**
     * The position of the cone
     */
    CONE_POSITION,
    // -------------------------------------- TO BE RENAMED -------------------------------------
    /**
     * The power given to the vertical slides
     */
    VERTICAL_SLIDE_POWER,
    /**
     * The X of the velocity of the robot
     */
    VELOCITY_X,

    /**
     * The Y of the velocity of the robot
     */
    VELOCITY_Y,
    // -------------------------------------- TO BE DELETED -------------------------------------
    /**
     * Reading of X-Value Encoder 1 (Left)
     */
    ENCODER_X_1,

    /**
     * Reading of X-Value Encoder 2 (Right)
     */
    ENCODER_X_2,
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
     * The speed of the robot
     */
    ROBOT_SPEED,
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
     * Reading of Y-Value Encoder
     */
    ENCODER_Y,

}