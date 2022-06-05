package team.techtigers.ftc.core.logging;

import org.tinylog.Logger;
import org.tinylog.core.LogEntry;
import org.tinylog.core.LogEntryValue;
import org.tinylog.writers.AbstractFormatPatternWriter;
import org.tinylog.writers.Writer;

import java.util.Collection;
import java.util.Map;

/**
 * Writes logs to a web server buffer that can then be sent by a web server to a remote client
 */
public class WebServerWriter extends AbstractFormatPatternWriter {

    /**
     * Initializes WebServerWriter and configures connection to web server
     * @param properties Configuration properties that are passed to the parent constructor
     */
    public WebServerWriter(final Map<String, String> properties) {
        super(properties);
    }

    // TODO: Replace placeholder functions to write messages to web server

    @Override
    public void write(LogEntry logEntry) {
        System.out.println(render(logEntry));
    }

    @Override
    public void flush() {
        System.out.flush();
    }

    @Override
    public void close() {}
}