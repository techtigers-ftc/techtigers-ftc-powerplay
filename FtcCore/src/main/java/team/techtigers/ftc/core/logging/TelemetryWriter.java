package team.techtigers.ftc.core.logging;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.tinylog.core.LogEntry;
import org.tinylog.writers.AbstractFormatPatternWriter;

import java.util.Map;

public class TelemetryWriter extends AbstractFormatPatternWriter {
    private static Telemetry telemtry;

    /**
     * @param properties Configuration for writer
     */
    public TelemetryWriter(Map<String, String> properties) {
        super(properties);
    }

    @Override
    public void write(LogEntry logEntry) throws Exception {
        if(telemtry != null) {
            telemtry.addLine(logEntry.getMessage());
        }
    }

    @Override
    public void flush() throws Exception {

    }

    @Override
    public void close() throws Exception {

    }

    public static void setTelemetry(Telemetry telemetry){
        TelemetryWriter.telemtry = telemetry;
    }
}
