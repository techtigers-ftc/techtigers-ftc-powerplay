package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * Enumeration to represent the possible heights of the arm when dropping
 */
public enum ArmHeight {
    /**
     * The height for dropping on a ground junction or the terminal
     */
    GROUND(2),

    /**
     * The height for dropping on a low junction
     */
    LOW(10),

    /**
     * The height for dropping on a medium junction
     */
    MEDIUM(15),

    /**
     * The height for dropping on a high junction
     */
    HIGH(25);

    public final double height;

    ArmHeight(double height) {
        this.height = height;
    }
}
