import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentParserTest {
    @Test
    public void testParse() {
        String s1 = "1;a;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z";
        String s2 = "1;a";
        String s3 = "1;a;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z;123";
        String s4 = "1;a;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z;";
        String s5 = ";a;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z";
        String s6 = "1;;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z";
        String s7 = ";;2024-03-30T22:30:00Z;2024-03-31T01:00:00Z";
        String s8 = "1;a;2024-0345-30T22:30:00Z;2024-03-31T01:00:00Z";
        String s9 = "1;a;2024-03-31T01:00:00Z;2024-03-30T22:30:00Z";
        Incident incident = IncidentParser.parse(s1);
        assertEquals(Duration.ofMinutes(150), incident.duration());
        assertEquals("1", incident.id());
        assertEquals("a", incident.service());
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(null));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s2));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s3));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s4));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s5));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s6));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s7));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s8));
        assertThrows(IllegalArgumentException.class, () -> IncidentParser.parse(s9));
    }
}
