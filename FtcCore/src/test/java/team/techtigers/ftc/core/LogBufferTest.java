package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import team.techtigers.ftc.core.logging.LogBuffer;

public class LogBufferTest {

    private String[] populateArray(int count) {
        String[] list = new String[count];
        for(int index=0; index<count; index++) {
            list[index] = "message-" + index;
        }
        return list;
    }

    private void populateBuffer(LogBuffer buffer, String[] messages) {
        for(String message: messages) {
            buffer.append(message);
        }
    }

    @Test
    @DisplayName("Add null message")
    public void testNullMessage() {
        LogBuffer buffer = new LogBuffer();

        assertThrows(NullPointerException.class, () -> {
            buffer.append(null);
        });
    }

    @Test
    @DisplayName("Add non null message")
    public void testAppend() {
        LogBuffer buffer = new LogBuffer(5);
        ArrayList<String> expected = new ArrayList<>();

        for (String message : populateArray(10)) {
            buffer.append(message);
            expected.add(message);
            assertArrayEquals(expected.toArray(), buffer.read(0));
        }
    }

    @Test
    @DisplayName("Read from an empty buffer")
    public void testReadEmpty() {
        LogBuffer buffer = new LogBuffer();
        assertEquals(0, buffer.read(0).length);
    }

    @Test
    @DisplayName("Read from start index to end")
    public void testReadStartIndex(){
        int length = 10;
        int startIndex = 2;
        LogBuffer buffer = new LogBuffer(100);

        assertEquals(0, buffer.read(0).length);

        String[] messages = populateArray(length);
        populateBuffer(buffer, messages);

        String[] expected = Arrays.copyOfRange(messages, startIndex, length);
        assertArrayEquals(expected, buffer.read(startIndex));
    }

    @Test
    @DisplayName("Read using start index and count")
    public void testReadStartAndCount(){
        int length = 10;
        int startIndex = 2;
        int count = 4;
        LogBuffer buffer = new LogBuffer(100);

        assertEquals(0, buffer.read(0).length);

        String[] messages = populateArray(length);
        populateBuffer(buffer, messages);

        String[] expected = Arrays.copyOfRange(messages, startIndex, startIndex + count);
        assertArrayEquals(expected, buffer.read(startIndex, count));
    }

    @Test
    @DisplayName("Read wraparound values")
    public void testBufferLoop(){
        int length = 5;
        int startIndex = 0;
        int count = 3;
        LogBuffer buffer = new LogBuffer(3);

        assertEquals(0, buffer.read(0).length);

        String[] messages = populateArray(length);
        populateBuffer(buffer, messages);

        String[] expected = new String[]{ messages[3], messages[4], messages[2]};
        for(String message: buffer.read(startIndex, count)) {
            System.out.println(message);
        }
//        System.out.println(expected);
//        System.out.println(buffer.read(startIndex, count));
        //assertArrayEquals(expected, buffer.read(startIndex, count));
    }
}
