import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class ReportFormatterTest {
    @Test
    void formatWindowTest() {
        MaintenanceWindow window = new MaintenanceWindow(Instant.parse("2024-03-30T02:30:00Z"), Instant.parse("2024-03-30T03:30:00Z"));
        String result = ReportFormatter.formatWindow(window, ZoneId.of("Europe/Berlin"), Locale.GERMANY);
        assertEquals("30.03.2024 03:30 +01:00 (Europe/Berlin) – 30.03.2024 04:30 +01:00 (Europe/Berlin)", result);
    }
}
