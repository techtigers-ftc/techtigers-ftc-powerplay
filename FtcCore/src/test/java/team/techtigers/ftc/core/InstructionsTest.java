package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class InstructionsTest {
    @Test
    @DisplayName("Throw error if key is null for setValue")
    public void testSetNullKey() {
        Instructions instructions = new Instructions();

        assertThrows(IllegalArgumentException.class, () -> instructions.setValue(null, 0));
    }

    @Test
    @DisplayName("Store instructions value")
    public void testValidKey() {
        Instructions instructions = new Instructions();

        instructions.setValue("Test", 0);
    }

    @Test
    @DisplayName("Throw error if key is null for getValue")
    public void testGetNullKey() {
        Instructions instructions = new Instructions();

        assertThrows(IllegalArgumentException.class, () -> instructions.getValue(null));
    }

    @Test
    @DisplayName("Throw error if key doesn't exist")
    public void testNoInputInInstructions() {
        Instructions instructions = new Instructions();

        assertThrows(IllegalArgumentException.class, () -> instructions.getValue("Test"));
    }

    @Test
    @DisplayName("Return value if key exists")
    public void testSetValue() {
        Instructions instructions = new Instructions();

        for (int i = 0; i < 10; i++) {
            double value = Math.random();
            instructions.setValue("Test", value);
            assertEquals(value, instructions.getValue("Test"));
        }
    }
}
