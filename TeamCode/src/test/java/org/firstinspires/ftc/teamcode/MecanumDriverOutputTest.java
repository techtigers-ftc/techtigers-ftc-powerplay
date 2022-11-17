package org.firstinspires.ftc.teamcode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.firstinspires.ftc.teamcode.outputs.FakeMecanumDriver;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.DecimalFormat;
import java.util.stream.Stream;

class MotorOutput {
    public double leftFront;
    public double leftBack;
    public double rightFront;
    public double rightBack;

    public MotorOutput(double leftFront, double leftBack, double rightFront, double rightBack) {
        this.leftFront = leftFront;
        this.leftBack = leftBack;
        this.rightFront = rightFront;
        this.rightBack = rightBack;
    }

    public double[] getPowers() {
        return new double[]{leftFront, leftBack, rightFront, rightBack};
    }
}

public class MecanumDriverOutputTest {
    private static Stream<Arguments> providesParametersForDrive() {
        return Stream.of(
                Arguments.of(
                        "Forward Drive 50%",
                        new FakeMecanumDriver(0.5, Math.PI/2, 0),
                        new MotorOutput(0.5, 0.5, 0.5, 0.5)
                ),
                Arguments.of(
                        "Forward Drive 100%",
                        new FakeMecanumDriver(1, Math.PI/2, 0),
                        new MotorOutput(1, 1, 1, 1)
                ),
                Arguments.of(
                        "Reverse Drive 50%",
                        new FakeMecanumDriver(0.5, 3*Math.PI/2, 0),
                        new MotorOutput(-0.5, -0.5, -0.5, -0.5)
                ),
                Arguments.of(
                        "Reverse Drive 100%",
                        new FakeMecanumDriver(1, 3*Math.PI/2, 0),
                        new MotorOutput(-1, -1, -1, -1)
                ),
                Arguments.of(
                        "Left Strafe 50%",
                        new FakeMecanumDriver(0.5, Math.PI, 0),
                        new MotorOutput(0.5, -0.5, -0.5, 0.5)
                ),
                Arguments.of(
                        "Left Strafe 100%",
                        new FakeMecanumDriver(1, Math.PI, 0),
                        new MotorOutput(1, -1, -1, 1)
                ),
                Arguments.of(
                        "Right Strafe 50%",
                        new FakeMecanumDriver(0.5, 0, 0),
                        new MotorOutput(-0.5, 0.5, 0.5, -0.5)
                ),
                Arguments.of(
                        "Right Strafe 100%",
                        new FakeMecanumDriver(1, 0, 0),
                        new MotorOutput(-1, 1, 1, -1)
                ),
                Arguments.of(
                        "Forward-Left Strafe 50%",
                        new FakeMecanumDriver(0.5, 3*Math.PI/4, 0),
                        new MotorOutput(0.5, 0, 0, 0.5)
                ),
                Arguments.of(
                        "Forward-Left Strafe 100%",
                        new FakeMecanumDriver(1, 3*Math.PI/4, 0),
                        new MotorOutput(1, 0, 0, 1)
                ),
                Arguments.of(
                        "Forward-Right Strafe 50%",
                        new FakeMecanumDriver(0.5, Math.PI/4, 0),
                        new MotorOutput(0, 0.5, 0.5, 0)
                ),
                Arguments.of(
                        "Forward-Right Strafe 100%",
                        new FakeMecanumDriver(1, Math.PI/4, 0),
                        new MotorOutput(0, 1, 1, 0)
                ),
                Arguments.of(
                        "Reverse-Left Strafe 50%",
                        new FakeMecanumDriver(0.5, 5*Math.PI/4, 0),
                        new MotorOutput(0, -0.5, -0.5, 0)
                ),
                Arguments.of(
                        "Reverse-Left Strafe 100%",
                        new FakeMecanumDriver(1, 5*Math.PI/4, 0),
                        new MotorOutput(0, -1, -1, 0)
                ),
                Arguments.of(
                        "Reverse-Right Strafe 50%",
                        new FakeMecanumDriver(0.5, 7*Math.PI/4, 0),
                        new MotorOutput(-0.5, 0, 0, -0.5)
                ),
                Arguments.of(
                        "Reverse-Right Strafe 100%",
                        new FakeMecanumDriver(1, 7*Math.PI/4, 0),
                        new MotorOutput(-1, 0, 0, -1)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        new FakeMecanumDriver(0, 0, 0.5),
                        new MotorOutput(0.5, 0.5, -0.5, -0.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        new FakeMecanumDriver(0, 0, 1),
                        new MotorOutput(1, 1, -1, -1)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        new FakeMecanumDriver(0, 0, -0.5),
                        new MotorOutput(-0.5, -0.5, 0.5, 0.5)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        new FakeMecanumDriver(0, 0, -1),
                        new MotorOutput(-1, -1, 1, 1)
                ),
                Arguments.of(
                        "Drive Forward 50% Turn right 25%",
                        new FakeMecanumDriver(.5, Math.PI/2, .25),
                        new MotorOutput(.75, .75, .25, .25)
                ),
                Arguments.of(
                        "Drive Forward 50% Turn left 25%",
                        new FakeMecanumDriver(.5, Math.PI/2, -.25),
                        new MotorOutput(.25, .25, .75, .75)
                ),
                Arguments.of(
                        "Drive Forward 100% Turn right 100%",
                        new FakeMecanumDriver(1, Math.PI/2, 1),
                        new MotorOutput(1, 1, 0, 0)
                ),
                Arguments.of(
                        "Drive Forward 100% Turn left 100%",
                        new FakeMecanumDriver(1, Math.PI/2, -1),
                        new MotorOutput(0, 0, 1, 1)
                ),
                Arguments.of(
                        "Drive Reverse 100% Turn right 100%",
                        new FakeMecanumDriver(-1, Math.PI/2, 1),
                        new MotorOutput(-1, -1, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse 100% Turn left 100%",
                        new FakeMecanumDriver(-1, Math.PI/2, -1),
                        new MotorOutput(0, 0, -1, -1)
                ),
                Arguments.of(
                        "Strafe right 100% Turn right 100%",
                        new FakeMecanumDriver(1, 0, 1),
                        new MotorOutput(-1, 1, 0, 0)
                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForDrive")
    public void testMecanumDrive(String title, FakeMecanumDriver input, MotorOutput output) {
//        DecimalFormat df = new DecimalFormat("###.###");
        double[] inputPowers = input.computeFinalPowers();
        double[] outputPowers = output.getPowers();
        assertEquals(Math.round(inputPowers[0]*100.)/100., outputPowers[0]);
        assertEquals(Math.round(inputPowers[1]*100.)/100., outputPowers[1]);
        assertEquals(Math.round(inputPowers[2]*100.)/100., outputPowers[2]);
        assertEquals(Math.round(inputPowers[3]*100.)/100., outputPowers[3]);
    }
}
