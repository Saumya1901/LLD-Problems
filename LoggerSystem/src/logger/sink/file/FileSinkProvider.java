package logger.sink.file;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import logger.config.LoggerConfig;

public final class FileSinkProvider {
    private final Map<Path, FileSink> sinks = new HashMap<>();
    //check then act pattern

    public synchronized FileSink getOrCreate(LoggerConfig config) {
        String location = config.sinkProperties().get("file_location");
        long maxFileSize = validateFileProperties(location, config.sinkProperties().get("max_file_size"));

        Path requested = Path.of(location).toAbsolutePath();
        Path path;
        try {
            path = resolvePath(requested);
        } catch (IOException failure) {
            throw new UncheckedIOException("Could not prepare log file " + requested, failure);
        }

        String timestampFormat = config.timestampFormat();
        FileSink existing = sinks.get(path);

        if (existing != null) {
            if (!existing.matchesSettings(maxFileSize, timestampFormat)) {
                throw new IllegalArgumentException("Conflicting log configuration for " + path);
            }
            return existing;
        }
        //creating the file sink based on the path
        FileSink sink = new FileSink(path, maxFileSize, timestampFormat);
        sinks.put(path, sink);
        return sink;
    }

    private long validateFileProperties(String location, String configuredMaxFileSize) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("file_location must be nonblank");
        }
        long maxFileSize = Long.parseLong(configuredMaxFileSize);
        if (maxFileSize <= 0) {
            throw new IllegalArgumentException("max_file_size must be positive");
        }
        return maxFileSize;
    }

    private Path resolvePath(Path requested) throws IOException {
        try {
            return requireRegularFile(requested.toRealPath());
        } catch (NoSuchFileException missing) {
            Path normalized = requested.normalize();
            Path parent = normalized.getParent();
            if (parent == null) {
                throw new IllegalArgumentException("Log destination needs a filename: " + requested);
            }
            Files.createDirectories(parent);
            Path resolved = parent.toRealPath().resolve(normalized.getFileName());
            try {
                return requireRegularFile(resolved.toRealPath());
            } catch (NoSuchFileException absent) {
                if (Files.isSymbolicLink(resolved)) {
                    throw absent;
                }
                return resolved;
            }
        }
    }

    private Path requireRegularFile(Path path) {
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("Log destination must be a regular file: " + path);
        }
        return path;
    }

}
