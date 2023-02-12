package team.techtigers.ftc.core.logging;

import java.util.Observable;

import static java.lang.Math.max;
import static java.lang.Math.min;

/**
 * Is a buffer to hold all the log statements that are outputted by the logger
 */
public class LogBuffer extends Observable {
    private final String[] logs;

    private int totalItemCount;
    private int startIndex;

    private final int bufferSize;
    private static LogBuffer instance;

    private static final int DEFAULT_BUFFER_SIZE = 5000;

    /**
     * Initializes logBuffer array and counters
     *
     * @param bufferSize The size of the buffer
     */
    private LogBuffer(int bufferSize) {
        logs = new String[bufferSize];
        startIndex = 0;
        totalItemCount = 0;

        this.bufferSize = bufferSize;
    }

    /**
     * Returns a singleton instance of the LogBuffer.
     *
     * @return The LogBuffer instance.
     */
    public static LogBuffer getInstance() {
        if (instance == null) {
            instance = new LogBuffer(DEFAULT_BUFFER_SIZE);
        }
        return instance;
    }

    /**
     * Appends The content to the end of the logs list
     *
     * @param content Holds the content of the new log
     */
    public void append(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Content for log is null");
        }

        logs[(startIndex + totalItemCount) % bufferSize] = content;

        if (totalItemCount == bufferSize) {
            startIndex = (startIndex + 1) % bufferSize;
        }
        totalItemCount = min(totalItemCount + 1, bufferSize);

        // Notifying all observers
        this.setChanged();
        this.notifyObservers(content);
    }

    /**
     * Reads all messages that are in the current buffer from a starting index
     *
     * @param startIndex Index of the first log that is returned
     * @return The list of messages
     */
    public String[] read(int startIndex) {
        return this.read(startIndex, totalItemCount);
    }

    /**
     * Reads all messages that are in the current buffer
     *
     * @return The list of messages
     */
    public String[] read() {
        return this.read(startIndex, totalItemCount);
    }

    /**
     * Returns a specified number of logs from a given starting point
     *
     * @param reqStartIndex Index of the first log that is returned
     * @param reqCount      Number of log messages requested
     * @return All logs from the start index to the end of the list
     */
    public String[] read(int reqStartIndex, int reqCount) {
        // Checks if the start index is starting on a null value
        if (reqStartIndex < 0) {
            throw new IllegalArgumentException("Start index cannot be negative (param 1)");
        }

        if (reqCount < 0) {
            throw new IllegalArgumentException("Count cannot be negative (param 2)");
        }

        // If there are not items in the buffer, return an empty array
        if (totalItemCount == 0) {
            return new String[]{};
        }

        // Validate reqStart Index
        int moduloShift = bufferSize - this.startIndex;
        int shiftedReqStartIndex = (reqStartIndex + moduloShift) % bufferSize;

        if (shiftedReqStartIndex >= totalItemCount) {
            throw new IllegalArgumentException("Start index reading from a null value");
        }

        // Calculate correct reqCount
        reqCount = min(totalItemCount - shiftedReqStartIndex, reqCount);

        String[] output = new String[reqCount];

        // Copy the items from buffer to output array
        for (int index = 0; index < reqCount; index++) {
            output[index] = logs[(reqStartIndex + index) % bufferSize];
        }

        return output;
    }

    /**
     * Reads logs a requested amount from the end of the logs
     *
     * @param count The amount of logs requested
     * @return The logs requested
     */
    public String[] tail(int count) {
        int startCount = max(totalItemCount - count, 0);
        return this.read(startCount);
    }
}