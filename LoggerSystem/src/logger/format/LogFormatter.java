package logger.format;

import logger.LogMessage;

public interface LogFormatter {
    String format(LogMessage message);
}
