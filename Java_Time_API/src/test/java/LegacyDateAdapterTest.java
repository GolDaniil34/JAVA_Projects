import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.*;

public class LegacyDateAdapterTest {
    @Test
    void NullArgumentsTest() {
        LegacyDateAdapter adapter = new LegacyDateAdapter();
        assertAll(() -> assertThrows(IllegalArgumentException.class,
                        () -> adapter.toInstant(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> adapter.toDate(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> adapter.toZonedDateTime(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> adapter.toGregorianCalendar(null)));
    }

    @Test
    void toInstantTest() {
        LegacyDateAdapter adapter = new LegacyDateAdapter();
        Date date = Date.from(Instant.parse("2024-03-30T12:30:45Z"));
        Instant result = adapter.toInstant(date);
        assertEquals(Instant.parse("2024-03-30T12:30:45Z"), result);
    }

    @Test
    void toDateTest() {
        LegacyDateAdapter adapter = new LegacyDateAdapter();
        Instant instant = Instant.parse("2024-03-30T12:30:45Z");
        Date result = adapter.toDate(instant);
        assertEquals(Date.from(instant), result);
    }

    @Test
    void toZonedDateTimeTest() {
        LegacyDateAdapter adapter = new LegacyDateAdapter();
        GregorianCalendar calendar = new GregorianCalendar(TimeZone.getTimeZone("Europe/Berlin"));
        calendar.setTimeInMillis(Instant.parse("2024-03-30T12:30:45Z").toEpochMilli());
        ZonedDateTime result = adapter.toZonedDateTime(calendar);
        assertEquals(Instant.parse("2024-03-30T12:30:45Z"), result.toInstant());
        assertEquals(ZoneId.of("Europe/Berlin"), result.getZone());
    }

    @Test
    void toGregorianCalendarTest() {
        LegacyDateAdapter adapter = new LegacyDateAdapter();
        ZonedDateTime dateTime = ZonedDateTime.of(2024, 3, 30, 12, 30, 45, 0, ZoneId.of("Europe/Berlin"));
        GregorianCalendar result = adapter.toGregorianCalendar(dateTime);
        assertEquals(dateTime.toInstant(), result.toInstant());
        assertEquals(dateTime.getZone(), result.toZonedDateTime().getZone());
    }
}
