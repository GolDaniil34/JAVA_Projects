import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.GregorianCalendar;

public class LegacyDateAdapter {
    Instant toInstant(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        return date.toInstant();
    }

    Date toDate(Instant instant) {
        if (instant == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        return Date.from(instant);
    }

    ZonedDateTime toZonedDateTime(GregorianCalendar calendar) {
        if (calendar == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        return calendar.toZonedDateTime();
    }

    GregorianCalendar toGregorianCalendar(ZonedDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        return GregorianCalendar.from(dateTime);
    }
}
