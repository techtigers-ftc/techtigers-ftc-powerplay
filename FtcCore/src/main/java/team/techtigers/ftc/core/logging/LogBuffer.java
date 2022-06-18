package team.techtigers.ftc.core.logging;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import static java.lang.Math.floor;
import static java.lang.Math.log;

/**
 * Is a buffer to hold all the log statements that are outputted by the logger
 */
public class LogBuffer {
    private List<String> logs;
    private int logCounter;

    private int bufferSize;

    /**
     * Initializes the list that holds the logs
     */
    public LogBuffer() {
        this(5000);
    }

    public LogBuffer(int bufferSize){
        logs = new ArrayList<String>();
        logCounter = 0;
        this.bufferSize = bufferSize;
    }

    /**
     * Appends The content to the end of the logs list
     *
     * @param content Holds the content of the new log
     */
    public void append(String content) {
        if (content != null) {
            if (logCounter < bufferSize){
                logs.add(logCounter, content);
            } else {
                logs.set(logCounter % bufferSize, content);
            }
            logCounter++;
        }
    }

    /**
     * Reads the whole log list and returns it
     *
     * @return Log list
     */
    public List<String> read() {
        return logs;
    }

    /**
     * Returns all logs from a given starting index
     *
     * @param startIndex Index of the first log that is returned
     * @return All logs from the start index to the end of the list
     */
    public List<String> read(int startIndex) {
        return this.read(startIndex, logs.size());
    }

    /**
     * Returns the logs between (and including) a specified start and end index
     *
     * @param startIndex Start of the reading
     * @param endIndex   End of the reading
     * @return list of all the logs between start and end index
     */
    public List<String> read(int startIndex, int endIndex) {
        return logs.subList(startIndex, endIndex);
    }
}
