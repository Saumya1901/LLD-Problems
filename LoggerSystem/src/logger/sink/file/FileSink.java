package logger.sink.file;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import logger.LogMessage;
import logger.format.ColorFormatter;
import logger.format.LogFormatter;
import logger.format.PlainTextFormatter;
import logger.sink.Sink;

public final class FileSink implements Sink {
    private final Path filePath;
    private final long maxFileSize;
    private final String timestampFormat;
    private final boolean colorEnabled;
    private final Object lock = new Object();
    private final LogRotator rotator;
    private final LogFormatter formatter;

    FileSink(Path filePath, long maxFileSize, String timestampFormat, boolean colorEnabled) {
        this.filePath = filePath;
        this.maxFileSize = maxFileSize;
        this.timestampFormat = timestampFormat;
        this.colorEnabled = colorEnabled;
        this.rotator = new LogRotator(maxFileSize);
        LogFormatter plain = new PlainTextFormatter(timestampFormat);
        this.formatter = colorEnabled ? new ColorFormatter(plain) : plain;
    }

    boolean matchesSettings(long maxFileSize, String timestampFormat, boolean colorEnabled) {
        return this.maxFileSize == maxFileSize && this.timestampFormat.equals(timestampFormat)
                && this.colorEnabled == colorEnabled;
    }

    @Override
    public void write(LogMessage message) {
        byte[] bytes = (formatter.format(message) + "\n").getBytes(StandardCharsets.UTF_8);
        synchronized (lock) {
            try {
                if (rotator.shouldRotate(filePath, bytes.length)) {
                    rotator.rotate(filePath);
                }
                Files.write(filePath, bytes, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException failure) {
                throw new UncheckedIOException("Could not write log file " + filePath, failure);
            }
        }
    }
}
