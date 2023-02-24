package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class StateTest {
    @Test
    @DisplayName("Throw error if key is null for setValue")
    public void testSetNullKey() {
        State state = State.initialize();

        assertThrows(IllegalArgumentException.class, () -> state.setValue(null, 0));
    }

    @Test
    @DisplayName("Store state value")
    public void testValidKey() {
        State state = State.initialize();

        state.setValue(StateKeys.ROBOT_HEADING, 0);
    }

    @Test
    @DisplayName("Throw error if key is null for getValue")
    public void testGetNullKey() {
        State state = State.initialize();

        assertThrows(IllegalArgumentException.class, () -> state.getValue(null));
    }

    @Test
    @DisplayName("Throw error if key doesn't exist")
    public void testNoInputInState() {
        State state = State.initialize();

        assertThrows(StatePropertyNotFoundException.class, () -> state.getValue(StateKeys.ROBOT_HEADING));
    }

    @Test
    @DisplayName("Return value if key exists")
    public void testSetValue() throws StatePropertyNotFoundException {
        State state = State.initialize();

        for (int i = 0; i < 10; i++) {
            double value = Math.random();
            state.setValue(StateKeys.ROBOT_HEADING, value);
            assertEquals(value, state.getValue(StateKeys.ROBOT_HEADING));
        }
    }
}
