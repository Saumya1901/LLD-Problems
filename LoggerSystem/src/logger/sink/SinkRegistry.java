package logger.sink;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import logger.LogLevel;

public final class SinkRegistry {
    private final Map<LogLevel, List<Sink>> registry = new EnumMap<>(LogLevel.class);

    public SinkRegistry() {
    }

    public void register(LogLevel level, Sink sink) {
        //added validations
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(sink, "sink");
        registry.computeIfAbsent(level, ignored -> new ArrayList<>()).add(sink);
    }

    public List<Sink> getSinks(LogLevel level) {
        Objects.requireNonNull(level, "level");
        return List.copyOf(registry.getOrDefault(level, List.of()));
    }
}
