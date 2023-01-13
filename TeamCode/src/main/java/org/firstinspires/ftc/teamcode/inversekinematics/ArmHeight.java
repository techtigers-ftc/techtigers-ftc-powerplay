package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * Enumeration to represent the possible heights of the arm when dropping
 */
public enum ArmHeight {
    /**
     * The height for receiving a cone from intake
     */
    RECEIVE,

    /**
     * The height for dropping on a ground junction or the terminal
     */
    GROUND,

    /**
     * The height for dropping on a low junction
     */
    LOW,

    /**
     * The height for dropping on a medium junction
     */
    MEDIUM,

    /**
     * The height for dropping on a high junction
     */
    HIGH
}
