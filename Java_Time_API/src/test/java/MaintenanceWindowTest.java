import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class MaintenanceWindowTest {
    @Test
    void CreateWindowTest() {
        Instant start = Instant.parse("2024-03-30T01:00:00Z");
        Instant end = Instant.parse("2024-03-30T02:30:00Z");
        MaintenanceWindow window = new MaintenanceWindow(start, end);
        assertAll(() -> assertEquals(start, window.start()), () -> assertEquals(end, window.end()), () -> assertEquals(Duration.ofMinutes(90), window.duration()));
    }

    @Test
    void CreateWindowTest2() {
        Instant instant = Instant.parse("2024-03-30T01:00:00Z");
        MaintenanceWindow window = new MaintenanceWindow(instant, instant);
        assertEquals(Duration.ZERO, window.duration());
    }

    @Test
    void createWindowTest3() {
        Instant end = Instant.parse("2024-03-30T02:00:00Z");
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceWindow(null, end));
    }

    @Test
    void CreateWindowTest4() {
        Instant start = Instant.parse("2024-03-30T01:00:00Z");
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceWindow(start, null));
    }

    @Test
    void CreateWindowTest5() {
        Instant start = Instant.parse("2024-03-30T02:00:00Z");
        Instant end = Instant.parse("2024-03-30T01:00:00Z");
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceWindow(start, end));
    }
}
