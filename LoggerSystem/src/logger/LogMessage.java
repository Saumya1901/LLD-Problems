package logger;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class LogMessage {
    private final UUID id;
    private final String content;
    private final String namespace;
    private final LogLevel level;
    private final Instant timestamp;
    private final String trackingId;
    private final String hostName;
    private final String instanceId;

    private LogMessage(String content, String namespace, LogLevel level, Instant timestamp,
                       String trackingId, String hostName, String instanceId) {
        this.content = Objects.requireNonNull(content, "content");
        this.namespace = Objects.requireNonNull(namespace, "namespace");
        this.level = Objects.requireNonNull(level, "level");
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp");
        this.trackingId = trackingId;
        this.hostName = hostName;
        this.instanceId = instanceId;
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String getNamespace() {
        return namespace;
    }

    public LogLevel getLevel() {
        return level;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getHostName() {
        return hostName;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public static final class LogMessageBuilder {
        private final String content;
        private final String namespace;
        private final LogLevel level;
        private final Instant timestamp;
        private String trackingId;
        private String hostName;
        private String instanceId;

        public LogMessageBuilder(String content, String namespace, LogLevel level, Instant timestamp) {
            this.content = content;
            this.namespace = namespace;
            this.level = level;
            this.timestamp = timestamp;
        }

        public LogMessageBuilder trackingId(String trackingId) {
            this.trackingId = trackingId;
            return this;
        }

        public LogMessageBuilder hostName(String hostName) {
            this.hostName = hostName;
            return this;
        }

        public LogMessageBuilder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        public LogMessage build() {
            return new LogMessage(content, namespace, level, timestamp, trackingId, hostName, instanceId);
        }
    }
}
