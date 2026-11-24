import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.zone.ZoneRules;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MaintenanceScheduler {
    private final Clock clock;

    public MaintenanceScheduler(Clock clock) {
        if (clock == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        this.clock = clock;
    }

    public MaintenanceWindow nextWindow(LocalDate date, LocalTime localStart, Duration duration, ZoneId zone, OverlapPolicy policy) {
        if (date == null || localStart == null || duration == null || zone == null || policy == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        if (duration.isZero() || duration.isNegative()) {
            throw new IllegalArgumentException("Invalid duration");
        }
        LocalDateTime startDate = LocalDateTime.of(date, localStart);
        ZoneRules rules = zone.getRules();
        List<ZoneOffset> offsets = rules.getValidOffsets(startDate);
        if (offsets.isEmpty()) {
            throw new DateTimeException("Invalid start date");
        } else if (offsets.size() == 1) {
            ZonedDateTime zonedStart = startDate.atZone(zone);
            Instant start = zonedStart.toInstant();
            Instant end = start.plus(duration);
            return new MaintenanceWindow(start, end);
        } else {
            if (policy == OverlapPolicy.EARLIER) {
                ZonedDateTime zonedStart = startDate.atZone(zone).withEarlierOffsetAtOverlap();
                Instant start = zonedStart.toInstant();
                Instant end = start.plus(duration);
                return new MaintenanceWindow(start, end);
            } else {
                ZonedDateTime zonedStart = startDate.atZone(zone).withLaterOffsetAtOverlap();
                Instant start = zonedStart.toInstant();
                Instant end = start.plus(duration);
                return new MaintenanceWindow(start, end);
            }
        }
    }

    public List<MaintenanceWindow> upcomingWindows(int days, LocalTime localStart, Duration duration, ZoneId zone, OverlapPolicy policy) {
        if (days < 0) {
            throw new IllegalArgumentException("Invalid days");
        }
        if (days == 0) {
            return Collections.emptyList();
        }
        if (localStart == null || duration == null || zone == null || policy == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        if (duration.isZero() || duration.isNegative()) {
            throw new IllegalArgumentException("Invalid duration");
        }
        LocalDate start = LocalDate.now(clock.withZone(zone));
        List<MaintenanceWindow> windows = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            MaintenanceWindow window = nextWindow(start, localStart, duration, zone, policy);
            windows.add(window);
            start = start.plusDays(1);
        }
        return windows;
    }
}
