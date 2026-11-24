import java.time.Duration;
import java.time.Instant;

public record MaintenanceWindow(Instant start, Instant end) {
    public MaintenanceWindow(Instant start, Instant end) {
        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        this.start = start;
        this.end = end;
    }

    public Duration duration() {
        return Duration.between(start, end);
    }
}
