import java.time.Duration;
import java.time.Instant;

public record Incident(String id, String service, Instant startedAt, Instant resolvedAt
) {
    public Incident(String id, String service, Instant startedAt, Instant resolvedAt) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cannot be null or empty");
        }
        if (service == null || service.isBlank()) {
            throw new IllegalArgumentException("service cannot be null or empty");
        }
        if (startedAt == null) {
            throw new IllegalArgumentException("startedAt cannot be null");
        }
        if (resolvedAt == null) {
            throw new IllegalArgumentException("resolvedAt cannot be null");
        }
        if (resolvedAt.isBefore(startedAt)) {
            throw new IllegalArgumentException("resolvedAt cannot be before startedAt");
        }
        this.id = id;
        this.service = service;
        this.startedAt = startedAt;
        this.resolvedAt = resolvedAt;
    }

    public Duration duration() {
        return Duration.between(startedAt, resolvedAt);
    }
}
