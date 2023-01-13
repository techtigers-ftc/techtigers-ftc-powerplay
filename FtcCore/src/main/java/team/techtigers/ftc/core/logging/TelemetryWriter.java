package team.techtigers.ftc.core.logging;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.json.JSONException;
import org.tinylog.core.LogEntry;
import org.tinylog.writers.AbstractFormatPatternWriter;

import java.util.Map;

public class TelemetryWriter extends AbstractFormatPatternWriter {
    private static Telemetry telemetry;

    /**
     * Initializes TelemetryWriter and configures connection to web server
     *
     * @param properties Configuration properties that are passed to the parent constructor
     */
    public TelemetryWriter(final Map<String, String> properties) {
        super(properties);
    }

    @Override
    public void write(LogEntry logEntry) throws JSONException {
        if(telemetry != null){
            telemetry.addLine(logEntry.getMessage());
            telemetry.addLine("Telemetry writer");
        }
        System.out.println("Message Written");
    }

    @Override
    public void flush() {
        // Will be implemented later
    }

    @Override
    public void close() {}


    public static void setTelemetry(Telemetry telemetry){
        TelemetryWriter.telemetry = telemetry;
        telemetry.addLine("Init telemetry in writer");
    }

}
