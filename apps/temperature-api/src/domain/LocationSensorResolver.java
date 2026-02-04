package domain;

public class LocationSensorResolver {

    public record Resolved(String location, String sensorId) {}

    public Resolved resolve(String location, String sensorId) {
        String loc = (location == null) ? "" : location.trim();
        String sid = (sensorId == null) ? "" : sensorId.trim();

        if (loc.isBlank()) {
            switch (sid) {
                case "1" -> loc = "Living Location";
                case "2" -> loc = "BedLocation";
                case "3" -> loc = "Kitchen";
                default -> loc = "Unknown";
            }
        }

        if (sid.isBlank()) {
            switch (loc) {
                case "Living Location" -> sid = "1";
                case "BedLocation" -> sid = "2";
                case "Kitchen" -> sid = "3";
                default -> sid = "0";
            }
        }

        return new Resolved(loc, sid);
    }
}
