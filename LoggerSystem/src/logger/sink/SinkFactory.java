package logger.sink;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import logger.config.LoggerConfig;

public final class SinkFactory {
    // Maps each sink type to a function that takes its configuration.
    private final Map<String, Function<LoggerConfig, Sink>> creators = new HashMap<>();

    public SinkFactory() {
    }

    public void register(String sinkType, Function<LoggerConfig, Sink> creator) {
        if (sinkType == null || sinkType.isBlank()) {
            throw new IllegalArgumentException("sinkType must be nonblank");
        }
        Objects.requireNonNull(creator, "creator");
        if (creators.putIfAbsent(sinkType, creator) != null) {
            throw new IllegalArgumentException("Sink type already registered: " + sinkType);
        }
    }

    public Sink create(LoggerConfig config) {
        Function<LoggerConfig, Sink> creator = creators.get(config.sinkType());
        if (creator == null) {
            throw new IllegalArgumentException("Unknown sink type: " + config.sinkType());
        }

        return Objects.requireNonNull(creator.apply(config), "Sink creator returned null");
    }
}
