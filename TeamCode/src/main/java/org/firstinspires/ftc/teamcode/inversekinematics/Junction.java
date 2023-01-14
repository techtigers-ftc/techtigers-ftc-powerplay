package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * The coordinates of each junction as according to the system on page 38 at
 * https://firstinspiresst01.blob.core.windows.net/first-energize-ftc/game-manual-part-2-traditional.pdf
 */
public enum Junction {

    V1(0, 0, ArmHeight.GROUND),
    ;

    public final double x;
    public final double y;
    public final ArmHeight height;

    Junction(double x, double y, ArmHeight height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }
}
