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
     * The power given to the intake servos
     */
    INTAKE_SERVO_POS,

    /**
     * The power given to the intake claw
     */
    INTAKE_CLAW,

    /**
     * The power given to the arm slides.
     */
    ARM_SLIDE_POWER,

    /**
     * The target position change given to the arm slides.
     */
    ARM_SLIDE_POSITION_CHANGE,

    /**
     * Tells what position the intake should go to
     */
    INTAKE_GOTO_POS,

    INTAKE_WAIT,

    /**
     * Tells if the intake should receive a cone
     */
    INTAKE_GOTO_RECEIVE,

    /**
     * If the distance sensor sense a cone near. 1 if true, 0 if false
     */
    INTAKE_CLAW_DISTANCE,

    /**
     * The quadrant the robot is in based on the position. Will be 0 if not in  a quadrant
     */
    ROBOT_QUADRANT,

    /**
     * The targeted x position of the arm
     */
    ARM_POS_X,

    /**
     * The targeted y position of the arm
     */
    ARM_POS_Y,

    /**
     * The targeted z (height) position of the arm
     */
    ARM_POS_Z,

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
    ARM_CLAW,

    /**
     * Controls the rotation servo
     */
    ARM_ROTATION,

    /**
     * Controls slide position
     */
    ARM_SLIDE_POS,

    /**
     * Heading of the robot according to the IMU
     */
    IMU_ROBOT_HEADING,

    /**
     * Position for the auto-op drop on the left side
     */
    AUTO_LEFT_POSITION,

    /**
     * Position for the auto-op drop on the right side
     */
    AUTO_RIGHT_POSITION,

    /**
     * The position of the cone
     */
    CONE_POSITION,

    /**
     * Whether the right camera is detecting
     */
    IS_RIGHT_CAMERA_DETECTING,

    /**
     * Whether the left camera is detecting
     */
    IS_LEFT_CAMERA_DETECTING,

    /**
     * Robot X according to the left camera
     */
    LEFT_CAM_ROBOT_X,

    /**
     * Robot Y according to the left camera
     */
    LEFT_CAM_ROBOT_Y,
    /**
     * Robot Heading according to the left camera
     */
    LEFT_CAM_ROBOT_HEADING,

    /**
     * Robot Velocity in the X direction
     */
    ROBOT_VELOCITY_X,
    /**
     * Robot velocity in the Y direction
     */
    ROBOT_VELOCITY_Y,

    /**
     * Robot X according to the right camera
     */
    RIGHT_CAM_ROBOT_X,
    /**
     * Robot Y according to the right camera
     */
    RIGHT_CAM_ROBOT_Y,
    /**
     * Robot heading according to the right camera
     */
    RIGHT_CAM_ROBOT_HEADING,

    /**
     * Robot X according to the deadwheels
     */
    DEADWHEEL_ROBOT_X,
    /**
     * Robot Y according to the deadwheels
     */
    DEADWHEEL_ROBOT_Y,
    /**
     * Robot Heading according to the deadwheels
     */
    DEADWHEEL_ROBOT_HEADING,

    /**
     * Left swivel servo angle
     */
    LEFT_SWIVEL_ANGLE,
    /**
     * Right swivel servo angle
     */
    RIGHT_SWIVEL_ANGLE,

    /**
     * Command to start an IK profile
     */
    START_IK_PROFILE,

    /**
     * Command to start a robot centric IK profile
     */
    START_ROBOT_IK_PROFILE,

    /**
     * Command to start a P2P drive for the robot. Different numbers represent different drives
     */
    START_P2P_DRIVE,

    /**
     * Cancels profiles running in the drive subsystem
     */
    DRIVER_CANCEL,

    /**
     * Cancels profiles running in the arm and intake subsystems
     */
    MANIPULATOR_CANCEL,

    /**
     * Parameters used while tuning values on the robot
     */
    TUNER_PARAM_1,
    TUNER_PARAM_2,
    TUNER_PARAM_3,
    TUNER_PARAM_4,
    TUNER_PARAM_5,
    TUNER_ACTION,
    TUNER_STATUS,
    TUNER_CANCEL,
    TUNER_AUTO_ADJUST,
    TEST_HUE,
    TEST_SATURATION,
    TEST_VALUE,
    CONE_STRIP_X_CENTER,
    CONE_STRIP_Y_CENTER,
    VERTICAL_SAFE_TOGGLE,
    HORIZONTAL_SAFE_TOGGLE,
    DISTANCE_SENSOR,
    IS_INTAKE_TUCKED,
    INTAKE_GROUND_POS,
    IS_ARM_DROPPING,
    CONES_LEFT,
    ARE_CONES_INTACT
}