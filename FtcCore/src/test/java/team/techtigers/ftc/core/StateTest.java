package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StateTest {
    @Test
    @DisplayName("Throw error if key is null for setValue")
    public void testSetNullKey() {
        State state = new State();

        assertThrows(IllegalArgumentException.class, () -> state.setValue(null, 0));
    }

    @Test
    @DisplayName("Store state value")
    public void testValidKey() {
        State state = new State();

        state.setValue("test", 0);
    }

    @Test
    @DisplayName("Throw error if key is null for getValue")
    public void testGetNullKey() {
        State state = new State();

        assertThrows(IllegalArgumentException.class, () -> state.getValue(null));
    }

    @Test
    @DisplayName("Throw error if key doesn't exist")
    public void testNoInputInState() {
        State state = new State();

        assertThrows(StatePropertyNotFoundException.class, () -> state.getValue("key does not exist"));
    }

    @Test
    @DisplayName("Return value if key exists")
    public void testSetValue() throws StatePropertyNotFoundException {
        State state = new State();

        for (int i = 0; i < 10; i++) {
            double value = Math.random();
            state.setValue("test", value);
            assertEquals(value, state.getValue("test"));
        }
    }
}
