public record CoordinatesDotRecords(double degrees, double minutes, double seconds) {


    public CoordinatesDotRecords {
    }

    public double roundToDegrees() {
        double totalDegrees = degrees + minutes / 60.0 + seconds / 3600.0;
        return Math.round(totalDegrees);
    }

    public static CoordinatesDotRecords add(CoordinatesDotRecords other1,CoordinatesDotRecords other2) {
        double totalDegrees = other1.degrees + other2.degrees;
        double totalMinutes = other1.minutes + other2.minutes;
        double totalSeconds = other1.seconds + other2.seconds;
        return new CoordinatesDotRecords(totalDegrees, totalMinutes, totalSeconds);
    }
}
