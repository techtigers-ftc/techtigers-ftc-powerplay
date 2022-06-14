package team.techtigers.ftc.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import team.techtigers.ftc.core.logging.LogBuffer;

public class LogBufferTest {

    @Test
    public void testRead() {
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        assertEquals(output, logBuffer.read());
    }

    @Test
    public void testAppend() {
        LogBuffer logBuffer = new LogBuffer();
        List<String> output = new ArrayList<>();

        logBuffer.append("hello");
        output.add("hello");

        assertEquals(output, logBuffer.read());
    }

    @Test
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

        assertEquals(output, logBuffer.read(2, 5)); // 2-5 (BOTH INCLUSIVE)
    }

}
