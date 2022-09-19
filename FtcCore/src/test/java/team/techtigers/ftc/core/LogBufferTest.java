package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.lang.reflect.Constructor;
import java.util.Observable;
import java.util.Observer;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import team.techtigers.ftc.core.logging.LogBuffer;

class LogBufferReadInputs {
    public int bufferSize;
    public String[] logRecords;
    public int readIndex;
    public int count;

    public LogBufferReadInputs(int bufferSize, String[] logRecords, int readIndex, int count) {
        this.bufferSize = bufferSize;
        this.logRecords = logRecords;
        this.readIndex = readIndex;
        this.count = count;
    }

    public LogBufferReadInputs(int bufferSize, String[] logRecords, int readIndex) {
        this(bufferSize, logRecords, readIndex, -1);
    }

    public LogBufferReadInputs(int bufferSize, String[] logRecords) {
        this(bufferSize, logRecords, -1, -1);
    }
}

class LogBufferObserver implements Observer {

    @Override
    public void update(Observable observable, Object o) {
    }
}

public class LogBufferTest {

    private static Stream<Arguments> provideParametersForStartAndCount() {
        return Stream.of(
                Arguments.of("No records - read(0, 0)", new LogBufferReadInputs(10, new String[0], 0, 0), new String[0]),
                Arguments.of("No records - read(0, 5)", new LogBufferReadInputs(10, new String[0], 0, 5), new String[0]),
                Arguments.of("5 records - read(0, 5)", new LogBufferReadInputs(10, createStringArray(5), 0, 5), createStringArray(5)),
                Arguments.of("5 records - read(0, 10)", new LogBufferReadInputs(10, createStringArray(5), 0, 10), createStringArray(5)),
                Arguments.of("15 records - read(0, 10)", new LogBufferReadInputs(10, createStringArray(15), 0, 10), createStringArray(5, 10)),
                Arguments.of("15 records - read(0, 2)", new LogBufferReadInputs(10, createStringArray(15), 0, 2), createStringArray(2, 10)),
                Arguments.of("15 records - read(8, 4)", new LogBufferReadInputs(10, createStringArray(15), 8, 4), createStringArray(4, 8)),
                Arguments.of("15 records - read(8, 4)", new LogBufferReadInputs(10, createStringArray(15), 8, 4), createStringArray(4, 8))
        );
    }

    private static Stream<Arguments> provideParametersForStart() {
        return Stream.of(
                Arguments.of("No records - read(0)", new LogBufferReadInputs(10, new String[0], 0), new String[0]),
                Arguments.of("5 records - read(0)", new LogBufferReadInputs(10, createStringArray(5), 0), createStringArray(5)),
                Arguments.of("5 records - read(2)", new LogBufferReadInputs(10, createStringArray(5), 2), createStringArray(3, 2)),
                Arguments.of("15 records - read(0)", new LogBufferReadInputs(10, createStringArray(15), 0), createStringArray(5, 10)),
                Arguments.of("15 records - read(5)", new LogBufferReadInputs(10, createStringArray(15), 5), createStringArray(10, 5)),
                Arguments.of("15 records - read(8)", new LogBufferReadInputs(10, createStringArray(15), 8), createStringArray(7, 8)),
                Arguments.of("5 records - read(2)", new LogBufferReadInputs(10, createStringArray(5), 2), createStringArray(3, 2))
        );
    }

    private static Stream<Arguments> provideParametersForNoArgs() {
        return Stream.of(
                Arguments.of("No records", new LogBufferReadInputs(10, new String[0]), new String[0]),
                Arguments.of("10 records", new LogBufferReadInputs(10, createStringArray(10)), createStringArray(10))
        );
    }

    private static Stream<Arguments> provideParametersForTail() {
        return Stream.of(
                Arguments.of("No records", new LogBufferReadInputs(10, new String[0], -1, 0), new String[0]),
                Arguments.of("5 records", new LogBufferReadInputs(10, createStringArray(10), -1, 5), createStringArray(5, 5)),
                Arguments.of("15 records", new LogBufferReadInputs(10, createStringArray(10), -1, 15), createStringArray(10, 0))
        );
    }

    private static String[] createStringArray(int count) {
        return createStringArray(count, 0);
    }

    private static String[] createStringArray(int count, int startIndex) {
        String[] list = new String[count];
        for (int index = 0; index < count; index++) {
            list[index] = "message-" + (startIndex + index);
        }
        return list;
    }

    private void populateBuffer(LogBuffer buffer, String[] messages) {
        for (String message : messages) {
            buffer.append(message);
        }
    }

    private static LogBuffer createInstance(int bufferSize) {
        try {
            Class[] args = new Class[]{int.class};
            Constructor<LogBuffer> constructor = LogBuffer.class.getDeclaredConstructor(args);
            constructor.setAccessible(true);
            return constructor.newInstance((Object) bufferSize);
        } catch (Exception e) {
            throw new RuntimeException("Unable to create LogBuffer using reflection");
        }
    }

    @Test
    @DisplayName("Add null message")
    public void testNullMessage() {
        LogBuffer buffer = createInstance(10);

        assertThrows(IllegalArgumentException.class, () -> buffer.append(null));
    }

    @Test
    @DisplayName("Add non null message")
    public void testAppend() {
        LogBuffer buffer = createInstance(100);
        buffer.append("test-123");
        assertArrayEquals(new String[]{"test-123"}, buffer.read(0));
    }

    @Test
    @DisplayName("Read from an empty buffer")
    public void testReadEmpty() {
        LogBuffer buffer = createInstance(10);
        assertEquals(0, buffer.read(0).length);
    }

    @Test
    @DisplayName("Read from start index to end")
    public void testReadStartIndex() {
        int length = 10;
        int startIndex = 2;
        LogBuffer buffer = createInstance(100);

        assertEquals(0, buffer.read(0).length);

        String[] messages = createStringArray(length);
        populateBuffer(buffer, messages);

        String[] expected = new String[length - startIndex];
        for (int i = 0; i < expected.length; i++) {
            expected[i] = messages[(startIndex + i) % length];
        }
        assertArrayEquals(expected, buffer.read(startIndex));
    }

    @Test
    @DisplayName("Test Singleton")
    public void testSingletonInstances() {
        LogBuffer buffer1 = LogBuffer.getInstance();
        LogBuffer buffer2 = LogBuffer.getInstance();

        assertEquals(buffer1, buffer2);
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("provideParametersForStartAndCount")
    @DisplayName("Read using start index and count")
    public void testReadStartAndCount(String title, LogBufferReadInputs inputs, String[] expected) {
        LogBuffer buffer = createInstance(inputs.bufferSize);

        assertEquals(0, buffer.read(0).length);

        populateBuffer(buffer, inputs.logRecords);

        assertArrayEquals(expected, buffer.read(inputs.readIndex, inputs.count));
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("provideParametersForNoArgs")
    @DisplayName("Read using start index and count")
    public void testReadNoArgs(String title, LogBufferReadInputs inputs, String[] expected) {
        LogBuffer buffer = createInstance(inputs.bufferSize);

        assertEquals(0, buffer.read(0).length);

        populateBuffer(buffer, inputs.logRecords);

        assertArrayEquals(expected, buffer.read());
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("provideParametersForStart")
    @DisplayName("Read using start index only")
    public void testReadStart(String title, LogBufferReadInputs inputs, String[] expected) {
        LogBuffer buffer = createInstance(inputs.bufferSize);

        assertEquals(0, buffer.read(0).length);

        populateBuffer(buffer, inputs.logRecords);

        assertArrayEquals(expected, buffer.read(inputs.readIndex));
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("provideParametersForTail")
    @DisplayName("Read from end and a count")
    public void testTailRead(String title, LogBufferReadInputs inputs, String[] expected) {
        LogBuffer buffer = createInstance(inputs.bufferSize);

        assertEquals(0, buffer.read(0).length);

        populateBuffer(buffer, inputs.logRecords);

        assertArrayEquals(expected, buffer.tail(inputs.count));
    }

    @Test
    @DisplayName("Test Observable")
    public void testObservable() {
        String message = "Test";
        LogBuffer buffer = LogBuffer.getInstance();
        Observer observer = mock(LogBufferObserver.class);

        buffer.addObserver(observer);

        buffer.append(message);
        verify(observer).update(buffer, message);
    }
}
