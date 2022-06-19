package team.techtigers.ftc.core.logging;

import static java.lang.Math.min;

/**
 * Is a buffer to hold all the log statements that are outputted by the logger
 */
public class LogBuffer {
    private String[] logs;

    private int endIndex;
    private int startIndex;

    private int bufferSize;

    private static final int DEFAULT_BUFFER_SIZE = 5000;

    /**
     * Initializes the class with a default buffer size
     */
    public LogBuffer() {
        this(DEFAULT_BUFFER_SIZE);
    }

    /**
     * Initializes logBuffer array and counters
     * @param bufferSize The size of the buffer
     */
    public LogBuffer(int bufferSize){
        logs = new String[bufferSize];
        startIndex = 0;
        endIndex = 0;

        this.bufferSize = bufferSize;
    }

    /**
     * Returns the length from a start index to an end index in the buffer
     * @param startIndex The requested starting index (inclusive)
     * @param endIndex The requested ending index (exclusive)
     * @return The length from start to end
     */
    private int getItemCount(int startIndex, int endIndex){
        return (endIndex - startIndex + logs.length) % logs.length;
    }

    /**
     * Appends The content to the end of the logs list
     *
     * @param content Holds the content of the new log
     */
    public void append(String content) {
        if (content == null) {
            throw new NullPointerException("Content for log is null");
        }

        logs[endIndex] = content;

        endIndex = (endIndex + 1)%bufferSize;
        if (endIndex == startIndex){
            startIndex++;
        }
    }

    /**
     * Reads all messages that are in the current buffer from a starting index
     *
     * @param startIndex Index of the first log that is returned
     * @return The list of messages
     */
    public String[] read(int startIndex) {
        int itemCount = getItemCount(startIndex, endIndex);
        return this.read(startIndex, itemCount);
    }

    /**
     * Returns a specified number of logs from a given starting point
     *
     * @param startIndex Index of the first log that is returned
     * @param numberOfElements Number of log messages requested
     * @return All logs from the start index to the end of the list
     */
    public String[] read(int startIndex, int numberOfElements) {
        // Checks if the start index is starting on a null value
        int requestedItemCount = getItemCount(startIndex, this.endIndex);
        int fullItemCount = getItemCount(this.startIndex, this.endIndex);

        if (requestedItemCount > fullItemCount){
            throw new IllegalArgumentException("Start index is out of range (arg 1)");
        }

        String[] output = new String[numberOfElements];

        if (startIndex == this.endIndex){
            return output;
        }

        int counter = 0;

        for (int index = 0; index < min(requestedItemCount, numberOfElements); index++){
            output[index] = logs[(startIndex + counter) % bufferSize];
            counter++;
        }

        return output;
    }

    /**
     * Returns the starting index value
     * @return The start index
     */
    public int getStartIndex(){
        return startIndex;
    }

    /**
     * Returns the ending index value
     * @return The end index
     */
    public int getEndIndex(){
        return endIndex;
    }
}