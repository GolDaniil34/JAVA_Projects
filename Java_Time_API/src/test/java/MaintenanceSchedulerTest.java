import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MaintenanceSchedulerTest {
    @Test
    void nextWindowTest1() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.fixed(Instant.parse("2024-03-01T00:00:00Z"), ZoneOffset.UTC));
        MaintenanceWindow window = scheduler.nextWindow(LocalDate.of(2024, 3, 15), LocalTime.of(10, 30), Duration.ofMinutes(90), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER);
        assertEquals(Instant.parse("2024-03-15T09:30:00Z"), window.start());
        assertEquals(Instant.parse("2024-03-15T11:00:00Z"), window.end());
    }

    @Test
    void  createMaintenanceSchedulerTest() {
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceScheduler(null));
    }

    @Test
    void nextWindowTest2() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        assertAll(() -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(null, LocalTime.NOON, Duration.ofHours(1), ZoneOffset.UTC, OverlapPolicy.EARLIER)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), null, Duration.ofHours(1), ZoneOffset.UTC, OverlapPolicy.EARLIER)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), LocalTime.NOON, null, ZoneOffset.UTC, OverlapPolicy.EARLIER)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), LocalTime.NOON, Duration.ofHours(1), null, OverlapPolicy.EARLIER)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), LocalTime.NOON, Duration.ofHours(1), ZoneOffset.UTC, null)));
    }

    @Test
    void nextWindowTest3() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        assertAll(() -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), LocalTime.NOON, Duration.ZERO, ZoneOffset.UTC, OverlapPolicy.EARLIER)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> scheduler.nextWindow(LocalDate.now(), LocalTime.NOON, Duration.ofSeconds(-1), ZoneOffset.UTC, OverlapPolicy.EARLIER)));
    }

    @Test
    void nextWindowTest4() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        assertThrows(DateTimeException.class, () -> scheduler.nextWindow(LocalDate.of(2024, 3, 31), LocalTime.of(2, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER));
    }

    @Test
    void nextWindowTest5() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        MaintenanceWindow window = scheduler.nextWindow(LocalDate.of(2024, 10, 27), LocalTime.of(2, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER);
        assertEquals(Instant.parse("2024-10-27T00:30:00Z"), window.start());
    }

    @Test
    void nextWindowTest6() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        MaintenanceWindow window = scheduler.nextWindow(LocalDate.of(2024, 10, 27), LocalTime.of(2, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.LATER);
        assertEquals(Instant.parse("2024-10-27T01:30:00Z"), window.start());
    }

    @Test
    void upcomingWindowsTest1() {
        Clock clock = Clock.fixed(Instant.parse("2024-03-29T23:00:00Z"), ZoneOffset.UTC);
        MaintenanceScheduler scheduler = new MaintenanceScheduler(clock);List<MaintenanceWindow> windows = scheduler.upcomingWindows(2, LocalTime.of(3, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER);
        assertEquals(2, windows.size());
        assertEquals(Instant.parse("2024-03-30T02:30:00Z"), windows.get(0).start());
        assertEquals(Instant.parse("2024-03-31T01:30:00Z"), windows.get(1).start());
        assertEquals(Duration.ofHours(23), Duration.between(windows.get(0).start(), windows.get(1).start()));
    }

    @Test
    void upcomingWindowsTest2() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.fixed(Instant.parse("2024-03-29T12:00:00Z"), ZoneOffset.UTC));
        List<MaintenanceWindow> windows = scheduler.upcomingWindows(0, LocalTime.of(3, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER);
        assertTrue(windows.isEmpty());
    }

    @Test
    void upcomingWindowsTest3() {
        MaintenanceScheduler scheduler = new MaintenanceScheduler(Clock.systemUTC());
        assertThrows(IllegalArgumentException.class, () -> scheduler.upcomingWindows(-1, LocalTime.of(3, 30), Duration.ofHours(1), ZoneId.of("Europe/Berlin"), OverlapPolicy.EARLIER));
    }
}
