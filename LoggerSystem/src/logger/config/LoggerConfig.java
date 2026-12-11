package logger.config;

import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Objects;
import logger.LogLevel;

public final class LoggerConfig {
    private final String timestampFormat;
    private final LogLevel logLevel;
    private final String sinkType;
    private final Map<String, String> sinkProperties;

    public LoggerConfig(String timestampFormat, LogLevel logLevel, String sinkType,
                        Map<String, String> sinkProperties) {
        if (timestampFormat == null || timestampFormat.isBlank()) {
            throw new IllegalArgumentException("timestampFormat must be nonblank");
        }
        DateTimeFormatter.ofPattern(timestampFormat);
        if (sinkType == null || sinkType.isBlank()) {
            throw new IllegalArgumentException("sinkType must be nonblank");
        }
        this.timestampFormat = timestampFormat;
        this.logLevel = Objects.requireNonNull(logLevel, "logLevel");
        this.sinkType = sinkType;
        this.sinkProperties = Map.copyOf(sinkProperties);
    }

    public String timestampFormat() {
        return timestampFormat;
    }

    public LogLevel logLevel() {
        return logLevel;
    }

    public String sinkType() {
        return sinkType;
    }

    public Map<String, String> sinkProperties() {
        return sinkProperties;
    }
}
