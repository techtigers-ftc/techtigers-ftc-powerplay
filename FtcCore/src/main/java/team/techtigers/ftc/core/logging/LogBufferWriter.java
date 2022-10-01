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
public class LogBufferWriter extends AbstractFormatPatternWriter {
    LogBuffer buffer;

    /**
     * Initializes LogBufferWriter and configures connection to web server
     *
     * @param properties Configuration properties that are passed to the parent constructor
     */
    public LogBufferWriter(final Map<String, String> properties) {
        super(properties);
        buffer = LogBuffer.getInstance();
    }

    @Override
    public void write(LogEntry logEntry) {
        buffer.append(this.render(logEntry));
    }

    @Override
    public void flush() {
        // Will be implemented later
    }

    @Override
    public void close() {
    }
}