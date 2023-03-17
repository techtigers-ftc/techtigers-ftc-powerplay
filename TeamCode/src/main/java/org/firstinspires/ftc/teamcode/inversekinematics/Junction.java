package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * The coordinates of each junction as according to the system on page 38 at
 * https://firstinspiresst01.blob.core.windows.net/first-energize-ftc/game-manual-part-2-traditional.pdf
 */
public enum Junction {
    V1(-2, 2, ArmHeight.GROUND),
    V2(-1, 2, ArmHeight.LOW),
    V3(0, 2, ArmHeight.GROUND),
    V4(1, 2, ArmHeight.LOW),
    V5(2, 2, ArmHeight.GROUND),

    W1(-2, 1, ArmHeight.LOW),
    W2(-1, 1, ArmHeight.MEDIUM),
    W3(0, 1, ArmHeight.HIGH),
    W4(1, 1, ArmHeight.MEDIUM),
    W5(2, 1, ArmHeight.LOW),

    X1(-2, 0, ArmHeight.GROUND),
    X2(-1, 0, ArmHeight.HIGH),
    X3(0, 0, ArmHeight.GROUND),
    X4(1, 0, ArmHeight.HIGH),
    X5(2, 0, ArmHeight.GROUND),

    Y1(-2, -1, ArmHeight.LOW),
    Y2(-1, -1, ArmHeight.MEDIUM),
    Y3(0, -1, ArmHeight.HIGH),
    Y4(1, -1, ArmHeight.MEDIUM),
    Y5(2, -1, ArmHeight.LOW),

    Z1(-2, -2, ArmHeight.GROUND),
    Z2(-1, -2, ArmHeight.LOW),
    Z3(0, -2, ArmHeight.GROUND),
    Z4(1, -2, ArmHeight.LOW),
    Z5(2, -2, ArmHeight.GROUND),
    ;

    private final double JUNCTION_DISTANCE = 59.69;

    public final double x;
    public final double y;
    public final ArmHeight armHeight;

    /**
     * Initializes the final properties of each enumeration
     *
     * @param x      The x-coordinate of the pole (in centimeters)
     * @param y      The y-coordinate of the pole (in centimeters)
     * @param height The height enumeration for the junction
     */
    Junction(double x, double y, ArmHeight height) {
        this.x = x * JUNCTION_DISTANCE;
        this.y = y * JUNCTION_DISTANCE;
        this.armHeight = height;
    }
}
