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
     The speed of the robot
     */
    ROBOT_SPEED,
    /**
     The X-component of the acceleration of the robot
     */
    ROBOT_ACCELERATION_X,
    /**
     The Y-component of the acceleration of the robot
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
     * Speed of the slide motor in ticks per second
     */
    SLIDE_TICKS_PER_SECOND;
    /**
     * ∆ ∆
     * \_/
     */
    public static final StateKeys Δ_LEFT_DIST = DELTA_LEFT_DIST;
    public static final StateKeys Δ_RIGHT_DIST = DELTA_RIGHT_DIST;
    public static final StateKeys Δ_BACK_DIST = DELTA_BACK_DIST;

}
