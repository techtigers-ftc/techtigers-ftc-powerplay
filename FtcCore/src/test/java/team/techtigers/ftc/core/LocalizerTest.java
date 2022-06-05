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
                Arguments.of("Test (Tommy) Innit", 0,0,0,0,0,0),
                Arguments.of("Test 1 rotation in Y", 0,0,8192,0,Math.PI*6,0),
                Arguments.of("Test 1 rotation in X", 8192,8192,0,Math.PI*6,0,0),
                Arguments.of("Test 1 rotation turn left", 8192,-8192,0,0,0,-37.699),
                Arguments.of("Test 1 rotation turn right", -8192,8192,0,0,0,37.699),
                Arguments.of("Test moving and turning 1 rotation", 8192,8192*2,8192,-28.274,0,18.85),
                Arguments.of("Test moving and turning with different values", 8192,8192*2,8192/2,-28.274,9.425,18.85)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForLocalization")
    public void testLocalization(String title, double leftTicks,double rightTicks,double backTicks, double x, double y, double h) throws StatePropertyNotFoundException {
        State state = new State();
        DecimalFormat df = new DecimalFormat("###.###");
        state.setValue("delta_right_ticks", rightTicks);
        state.setValue("delta_left_ticks", leftTicks);
        state.setValue("delta_back_ticks", backTicks);
        IInput localization = new Localizer();
        localization.init(state);
        localization.update(state);

        if (title != ("Test 1 rotation turn left") && title != "Test 1 rotation turn right") {
            assertEquals(df.format(state.getValue("RobotX")), df.format(x));
            assertEquals(df.format(state.getValue("RobotY")), df.format(y));
        }
        assertEquals(df.format(state.getValue("RobotHeading")), df.format(h));

    }
}
