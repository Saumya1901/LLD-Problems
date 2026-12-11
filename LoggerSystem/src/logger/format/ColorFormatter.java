package logger.format;

import java.util.Objects;
import logger.LogMessage;

public final class ColorFormatter implements LogFormatter {
    private static final String RESET = "\u001B[0m";
    private final LogFormatter delegate;

    public ColorFormatter(LogFormatter delegate) {
        this.delegate = Objects.requireNonNull(delegate, "delegate");
    }

    @Override
    public String format(LogMessage message) {
        String color = switch (message.getLevel()) {
            case DEBUG -> "\u001B[36m";
            case INFO -> "\u001B[32m";
            case WARN -> "\u001B[33m";
            case ERROR -> "\u001B[31m";
            case FATAL -> "\u001B[1;31m";
        };
        return color + delegate.format(message) + RESET;
    }
}
