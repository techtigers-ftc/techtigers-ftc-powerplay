package team.techtigers.ftc.core;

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

import team.techtigers.ftc.core.inputs.Localizer;

public class LocalizerTest {

    private static Stream<Arguments> providesParametersForLocalization() {

        return Stream.of(
                Arguments.of("Test init", new Inputs(0,0,0), new Outputs(0,0,0)),
                Arguments.of("Test 1 rotation in Y", new Inputs(0, 0, 8192) , new Outputs(0, Math.PI * 6, 0)),
                Arguments.of("Test 1 rotation in X", new Inputs(8192, 8192, 0), new Outputs(Math.PI * 6, 0, 0)),
                Arguments.of("Test 1 rotation turn left", new Inputs(8192, -8192, 0), new Outputs(0, 0, -37.699)),
                Arguments.of("Test 1 rotation turn right", new Inputs( -8192, 8192, 0), new Outputs(0, 0, 37.699)),
                Arguments.of("Test moving and turning 1 rotation", new Inputs(8192, 8192 * 2, 8192), new Outputs( -28.274, 0, 18.85)),
                Arguments.of("Test moving and turning with different values", new Inputs(8192, 8192 * 2, 8192 / 2), new Outputs(-28.274, 9.425, 18.85))
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForLocalization")
    public void testLocalization(String title, Inputs inputs, Outputs outputs) throws StatePropertyNotFoundException {
        State state = new State();
        DecimalFormat df = new DecimalFormat("###.###");
        state.setValue("delta_right_ticks", inputs.rightTicks);
        state.setValue("delta_left_ticks", inputs.leftTicks);
        state.setValue("delta_back_ticks", inputs.backTicks);
        IInput localization = new Localizer();
        localization.init(state);
        localization.update(state);

        if (title != ("Test 1 rotation turn left") && title != "Test 1 rotation turn right") {
            assertEquals(df.format(state.getValue("RobotX")), df.format(outputs.x));
            assertEquals(df.format(state.getValue("RobotY")), df.format(outputs.y));
        }
        assertEquals(df.format(state.getValue("RobotHeading")), df.format(outputs.h));

    }

}

class Inputs{
    public double leftTicks;
    public double rightTicks;
    public double backTicks;

    public Inputs(double leftTicks, double rightTicks, double backTicks){
        this.leftTicks = leftTicks;
        this.rightTicks = rightTicks;
        this.backTicks = backTicks;
    }

}

class Outputs {
    public double x;
    public double y;
    public double h;

    public Outputs(double x, double y, double h){
        this.x = x;
        this.y = y;
        this.h = h;
    }
}
