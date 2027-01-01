package org.firstinspires.ftc.teamcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.text.DecimalFormat;
import java.util.stream.Stream;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;

public class DeadwheelLocalizerTest {

    private static Stream<Arguments> providesParametersForLocalization() {

        return Stream.of(
                Arguments.of("Test init", new Inputs(0, 0, 0), new Outputs(0, 0, 0)),
                Arguments.of("Test 1 rotation in Y", new Inputs(0, 0, 10), new Outputs(0, 10, 0)),
                Arguments.of("Test 1 rotation in X", new Inputs(10, 10, 0), new Outputs(10, 0, 0)),
                Arguments.of("Test 1 rotation turn left", new Inputs(10, -10, 0), new Outputs(0, 0, -20)),
                Arguments.of("Test 1 rotation turn right", new Inputs(-10, 10, 0), new Outputs(0, 0, 20)),
                Arguments.of("Test moving and turning 1 rotation", new Inputs(10, 20, 10), new Outputs(4.255, -14.384, 10)),
                Arguments.of("Test moving and turning with different values", new Inputs(10, 20, 5), new Outputs(-0.54, -15.802, 10))
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForLocalization")
    public void testLocalization(String title, Inputs inputs, Outputs outputs) throws StatePropertyNotFoundException {
//        State state = new State();
        DecimalFormat df = new DecimalFormat("###.###");
//        state.setValue(StateKeys.DELTA_RIGHT_DIST, inputs.rightDist);
//        state.setValue(StateKeys.DELTA_LEFT_DIST, inputs.leftDist);
//        state.setValue(StateKeys.DELTA_BACK_DIST, inputs.backDist);
//        IInput localization = new DeadwheelLocalizer();
//        localization.init(state);
//        localization.update(state);

        if (!title.equals("Test 1 rotation turn left") && !title.equals("Test 1 rotation turn right")) {
//            assertEquals(df.format(state.getValue(StateKeys.ROBOT_X)), df.format(outputs.x));
//            assertEquals(df.format(state.getValue(StateKeys.ROBOT_Y)), df.format(outputs.y));
        }
//        assertEquals(df.format(state.getValue(StateKeys.ROBOT_HEADING)), df.format(outputs.h));

    }

}

class Inputs {
    public double leftDist;
    public double rightDist;
    public double backDist;

    public Inputs(double leftTicks, double rightTicks, double backTicks) {
        this.leftDist = leftTicks;
        this.rightDist = rightTicks;
        this.backDist = backTicks;
    }

}

class Outputs {
    public double x;
    public double y;
    public double h;

    public Outputs(double x, double y, double h) {
        this.x = x;
        this.y = y;
        this.h = h;
    }
}
