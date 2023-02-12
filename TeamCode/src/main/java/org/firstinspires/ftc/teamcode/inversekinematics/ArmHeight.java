package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * Enumeration to represent the possible heights of the arm when dropping
 */
public enum ArmHeight {
    /**
     * The height for dropping on a ground junction or the terminal
     */
    GROUND(3.81),

    /**
     * The height for dropping on a low junction
     */
    LOW(34.29),

    /**
     * The height for dropping on a medium junction
     */
    MEDIUM(59.69),

    /**
     * The height for dropping on a high junction
     */
    HIGH(85.09);

    public final double height;

    ArmHeight(double height) {
        this.height = height;
    }
}
