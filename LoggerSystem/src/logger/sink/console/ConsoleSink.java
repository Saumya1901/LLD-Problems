package logger.sink.console;

import java.io.PrintStream;
import java.util.Objects;
import logger.LogMessage;
import logger.config.LoggerConfig;
import logger.format.ColorFormatter;
import logger.format.LogFormatter;
import logger.format.PlainTextFormatter;
import logger.sink.Sink;

public final class ConsoleSink implements Sink {
    private final PrintStream output;
    private final LogFormatter formatter;

    public ConsoleSink(LoggerConfig config) {
        this(config, System.out);
    }

    public ConsoleSink(LoggerConfig config, PrintStream output) {
        this.output = Objects.requireNonNull(output, "output");
        LogFormatter plain = new PlainTextFormatter(config.timestampFormat());
        this.formatter = Boolean.parseBoolean(config.sinkProperties().get("color"))
                ? new ColorFormatter(plain)
                : plain;
    }

    @Override
    public void write(LogMessage message) {
        output.println(formatter.format(message));
    }
}
