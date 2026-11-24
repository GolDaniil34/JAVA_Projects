import java.time.Instant;
import java.time.format.DateTimeParseException;

public class IncidentParser {
    public static Incident parse(String line) {
        if (line == null) {
            throw new IllegalArgumentException("Cannot parse null line");
        }
        String[] args = line.split(";", -1);
        if (args.length != 4) {
            throw new IllegalArgumentException("Invalid incident format");
        }
        if (args[0].isBlank() || args[1].isBlank()) {
            throw new IllegalArgumentException("Invalid incident format");
        }
        Instant startedAt;
        Instant resolvedAt;
        try {
            startedAt = Instant.parse(args[2]);
            resolvedAt = Instant.parse(args[3]);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid incident format", e);
        }
        if (resolvedAt.isBefore(startedAt)) {
            throw new IllegalArgumentException("Invalid incident format");
        }
        return new Incident(args[0], args[1], startedAt, resolvedAt);
    }
}
