package team.techtigers.ftc.core.logging;

import java.util.ArrayList;
import java.util.List;

/**
 * Is a buffer to hold all the log statements that are outputted by the logger
 *
 */
public class LogBuffer {
    List<String> logs;

    /**
     * Initializes the list that holds the logs
     */
    public LogBuffer(){
        logs = new ArrayList<String>();
    }

    /**
     * Appends The content to the end of the logs list
     * @param content Holds the content of the new log
     */
    public void append(String content){
        logs.add(content);
    }

    /**
     * Reads the whole log list and returns it
     * @return Log list
     */
    public List<String> read(){
        return logs;
    }

    /**
     * Returns all logs from a given starting index
     * @param startIndex Index of the first log that is returned
     * @return All logs from the start index to the end of the list
     */
    public List<String> read( int startIndex){
        List<String> output = new ArrayList<>();

        for (int i = startIndex; i < logs.size(); i++) {
            output.add(logs.get(i));
        }
        return output;
    }

    /**
     * Returns the logs between (and including) a specified start and end index
     * @param startIndex Start of the reading
     * @param endIndex End of the reading
     * @return list of all the logs between start and end index
     */
    public List<String> read( int startIndex, int endIndex){
        List<String> output = new ArrayList<>();

        for (int i = startIndex; i < (endIndex+1); i++) {
            output.add(logs.get(i));
        }
        return output;
    }
}
