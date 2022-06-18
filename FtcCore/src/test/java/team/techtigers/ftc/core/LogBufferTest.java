package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import team.techtigers.ftc.core.logging.LogBuffer;

public class LogBufferTest {

    @Test
    @DisplayName("Test read function on an empty array")
    public void testReadEmpty() {
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        assertEquals(output, logBuffer.read());
    }

    @Test
    @DisplayName("Test append function")
    public void testAppend() {
        // Test append with multiple lines
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        logBuffer.append("hello");
        output.add("hello");

        assertEquals(output, logBuffer.read());
    }

    @Test
    @DisplayName("Test read with only start index")
    public void testReadStartIndex(){
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        assertEquals(output, logBuffer.read());

        logBuffer.append("hello");
        logBuffer.append("foo");
        logBuffer.append("bar");
        logBuffer.append("hi");
        logBuffer.append("poo");

        output.add("bar");
        output.add("hi");
        output.add("poo");

        assertEquals(output, logBuffer.read(2));
    }

    @Test
    @DisplayName("Test read with start and end index")
    public void testReadStartAndEndIndex(){
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        assertEquals(output, logBuffer.read());

        logBuffer.append("hello"); //0
        logBuffer.append("foo"); //1
        logBuffer.append("bar"); //2
        logBuffer.append("hi"); //3
        logBuffer.append("poo"); //4
        logBuffer.append("oop"); //5
        logBuffer.append("wasd"); //6

        output.add("bar");
        output.add("hi");
        output.add("poo");
        output.add("oop");

        assertEquals(output, logBuffer.read(2, 6)); // 2-6 (Not including 6)
    }

    @Test
    @DisplayName("Test buffer loop")
    public void testBufferLoop(){
        LogBuffer logBuffer = new LogBuffer(3);
        List<String> output = new ArrayList<>();

        logBuffer.append("foo"); // 1
        logBuffer.append("bar"); // 2
        logBuffer.append("ink"); // 3
        logBuffer.append("set"); // 4 (but overwrites 1)

        output.add("set");
        output.add("bar");
        output.add("ink");

        assertEquals(output, logBuffer.read(0)); // 4, 2, 3
    }
}
