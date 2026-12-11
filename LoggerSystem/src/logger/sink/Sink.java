package logger.sink;

import logger.LogMessage;

public interface Sink {
    void write(LogMessage message);
}
