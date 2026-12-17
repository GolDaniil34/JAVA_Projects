import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ReportFormatter {
    public static String formatWindow(MaintenanceWindow window, ZoneId zone, Locale locale) {
        if (window == null || zone == null || locale == null) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        ZonedDateTime zonedStart = window.start().atZone(zone);
        ZonedDateTime zonedEnd = window.end().atZone(zone);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm XXX (VV)", locale);
        return zonedStart.format(formatter) + " – " + zonedEnd.format(formatter);
    }
}
