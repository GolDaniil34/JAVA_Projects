import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentAnalyticsTest {
    private final Incident incident1 = new Incident("1", "a", Instant.parse("2024-03-30T22:30:00Z"), Instant.parse("2024-03-31T01:00:00Z"));
    private final Incident incident2 = new Incident("2", "b", Instant.parse("2024-03-30T23:30:00Z"), Instant.parse("2024-03-31T00:15:00Z"));

    @Test
    public void totalDowntimeTest() {
        List<Incident> incidents = List.of(incident1, incident2);
        assertEquals(Duration.ofMinutes(195), IncidentAnalytics.totalDowntime(incidents));
        assertEquals(Duration.ZERO, IncidentAnalytics.totalDowntime(List.of()));
        assertThrows(IllegalArgumentException.class, () -> IncidentAnalytics.totalDowntime(null));
    }

    @Test
    public void averageDowntimeTest() {
        List<Incident> incidents = List.of(incident1, incident2);
        assertEquals(Duration.ofSeconds(5850), IncidentAnalytics.averageDowntime(incidents));
        Incident first = new Incident("1", "a", Instant.EPOCH, Instant.EPOCH.plusNanos(1));
        Incident second = new Incident("2", "a", Instant.EPOCH, Instant.EPOCH.plusNanos(2));
        assertEquals(Duration.ofNanos(1), IncidentAnalytics.averageDowntime(List.of(first, second)));
        assertEquals(Duration.ZERO, IncidentAnalytics.averageDowntime(List.of()));
        assertThrows(IllegalArgumentException.class, () -> IncidentAnalytics.averageDowntime(null));
    }

    @Test
    public void longestIncidentTest() {
        assertEquals(Optional.of(incident1), IncidentAnalytics.longestIncident(List.of(incident1, incident2)));
        assertEquals(Optional.empty(), IncidentAnalytics.longestIncident(List.of()));
        Incident earlier = new Incident("B", "a", Instant.parse("2024-03-30T10:00:00Z"), Instant.parse("2024-03-30T11:00:00Z"));
        Incident later = new Incident("A", "a", Instant.parse("2024-03-30T12:00:00Z"), Instant.parse("2024-03-30T13:00:00Z"));
        assertEquals(Optional.of(earlier), IncidentAnalytics.longestIncident(List.of(later, earlier)));
        Incident first = new Incident("B", "a", Instant.EPOCH, Instant.EPOCH.plusSeconds(3600));
        Incident second = new Incident("A", "a", Instant.EPOCH, Instant.EPOCH.plusSeconds(3600));
        assertEquals(Optional.of(second), IncidentAnalytics.longestIncident(List.of(first, second)));
        assertThrows(IllegalArgumentException.class, () -> IncidentAnalytics.longestIncident(null));
    }

    @Test
    public void groupByStartDateTest() {
        ZoneId zone = ZoneId.of("Europe/Berlin");
        Incident first = new Incident("1", "a", Instant.parse("2024-03-30T23:30:00Z"), Instant.parse("2024-03-31T00:00:00Z"));
        Map<LocalDate, List<Incident>> result = IncidentAnalytics.groupByStartDate(List.of(first), zone);
        assertEquals(List.of(first), result.get(LocalDate.of(2024, 3, 31)));
        zone = ZoneId.of("UTC");
        Incident later = new Incident("B", "a", Instant.parse("2024-03-31T10:00:00Z"), Instant.parse("2024-03-31T11:00:00Z"));
        Incident earlier = new Incident("A", "a", Instant.parse("2024-03-31T09:00:00Z"), Instant.parse("2024-03-31T10:00:00Z"));
        result = IncidentAnalytics.groupByStartDate(List.of(later, earlier), zone);
        assertEquals(List.of(earlier, later), result.get(LocalDate.of(2024, 3, 31)));
        assertTrue(IncidentAnalytics.groupByStartDate(List.of(), ZoneId.of("UTC")).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> IncidentAnalytics.groupByStartDate(null, ZoneId.of("UTC")));
        assertThrows(IllegalArgumentException.class, () -> IncidentAnalytics.groupByStartDate(List.of(), null));
    }
}
