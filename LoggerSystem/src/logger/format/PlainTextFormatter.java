package logger.format;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import logger.LogMessage;

public final class PlainTextFormatter implements LogFormatter {
    private final DateTimeFormatter timestampFormatter;

    public PlainTextFormatter(String timestampFormat) {
        timestampFormatter = DateTimeFormatter.ofPattern(timestampFormat)
                .withZone(ZoneId.systemDefault());
    }

    @Override
    public String format(LogMessage message) {
        StringBuilder line = new StringBuilder()
                .append(message.getLevel()).append(" [")
                .append(timestampFormatter.format(message.getTimestamp())).append("] ")
                .append(message.getNamespace()).append(' ').append(message.getContent());
        appendMetadata(line, "trackingId", message.getTrackingId());
        appendMetadata(line, "hostName", message.getHostName());
        appendMetadata(line, "instanceId", message.getInstanceId());
        return line.toString();
    }

    private void appendMetadata(StringBuilder line, String name, String value) {
        if (value != null) {
            line.append(' ').append(name).append('=').append(value);
        }
    }
}
