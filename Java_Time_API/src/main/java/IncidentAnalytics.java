import java.math.BigInteger;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

public class IncidentAnalytics {
    public static Duration totalDowntime(List<Incident> incidents) {
        if (incidents == null) {
            throw new IllegalArgumentException("Invalid incident list");
        }
        if (incidents.isEmpty()) {
            return Duration.ZERO;
        }
        Duration total = Duration.ZERO;
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null elements");
            }
            total = total.plus(incident.duration());
        }
        return total;
    }

    public static Duration averageDowntime(List<Incident> incidents) {
        if (incidents == null) {
            throw new IllegalArgumentException("Invalid incident list");
        }
        if (incidents.isEmpty()) {
            return Duration.ZERO;
        }
        BigInteger totalNanos = BigInteger.ZERO;
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null elements");
            }
            totalNanos = totalNanos.add(BigInteger.valueOf(incident.duration().getSeconds()).multiply(BigInteger.valueOf(1_000_000_000L)).add(BigInteger.valueOf(incident.duration().getNano())));
        }
        BigInteger averageNanos = totalNanos.divide(BigInteger.valueOf(incidents.size()));
        BigInteger averageSeconds = averageNanos.divide(BigInteger.valueOf(1_000_000_000L));
        averageNanos = averageNanos.subtract(averageSeconds.multiply(BigInteger.valueOf(1_000_000_000L)));
        return Duration.ofSeconds(averageSeconds.longValueExact(), averageNanos.longValueExact());
    }

    public static Optional<Incident> longestIncident(List<Incident> incidents) {
        if (incidents == null) {
            throw new IllegalArgumentException("Invalid incident list");
        }
        if (incidents.isEmpty()) {
            return Optional.empty();
        }
        if (incidents.get(0) == null) {
            throw new IllegalArgumentException("Incident list cannot contain null elements");
        }
        Incident longestIncident = incidents.get(0);
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null elements");
            }
            if (longestIncident.duration().equals(incident.duration())) {
                if (longestIncident.startedAt().equals(incident.startedAt())) {
                    if (longestIncident.id().compareTo(incident.id()) > 0) {
                        longestIncident = incident;
                    }
                } else {
                    if (longestIncident.startedAt().compareTo(incident.startedAt()) > 0) {
                        longestIncident = incident;
                    }
                }
            } else {
                if (longestIncident.duration().compareTo(incident.duration()) < 0) {
                    longestIncident = incident;
                }
            }
        }
        return Optional.of(longestIncident);
    }

    public static Map<LocalDate, List<Incident>> groupByStartDate(List<Incident> incidents, ZoneId zone) {
        if (incidents == null) {
            throw new IllegalArgumentException("Invalid incident list");
        }
        if (zone == null) {
            throw new IllegalArgumentException("Invalid zone id");
        }
        if (incidents.isEmpty()) {
            return Collections.emptyMap();
        }
        Map<LocalDate, List<Incident>> groupedIncidents = new TreeMap<>();
        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null elements");
            }
            LocalDate date = incident.startedAt().atZone(zone).toLocalDate();
            groupedIncidents.computeIfAbsent(date,k -> new ArrayList<>()).add(incident);
        }
        for (LocalDate date : groupedIncidents.keySet()) {
            groupedIncidents.get(date).sort(Comparator.comparing(Incident::startedAt).thenComparing(Incident::id));
        }
        return groupedIncidents;
    }
}
