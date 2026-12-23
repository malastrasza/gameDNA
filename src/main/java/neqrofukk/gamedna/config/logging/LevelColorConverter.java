package neqrofukk.gamedna.config.logging;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.CompositeConverter;

/** Applies one ANSI foreground color to the complete formatted log event. */
public class LevelColorConverter extends CompositeConverter<ILoggingEvent> {

    private static final String RESET = "\u001B[0m";
    private static final String SEA_GREEN = "\u001B[96m";
    private static final String ORIGINAL_GREEN = "\u001B[92m";
    private static final String MUTED_YELLOW = "\u001B[93m";

    @Override
    protected String transform(ILoggingEvent event, String message) {
        String color = switch (event.getLevel().toInt()) {
            case Level.DEBUG_INT, Level.TRACE_INT -> SEA_GREEN;
            case Level.INFO_INT -> ORIGINAL_GREEN;
            case Level.WARN_INT -> MUTED_YELLOW;
            case Level.ERROR_INT -> "\u001B[31m"; // red
            default -> "";
        };

        return color + message + RESET;
    }
}
