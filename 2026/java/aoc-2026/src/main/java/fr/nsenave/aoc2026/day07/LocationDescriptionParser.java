package fr.nsenave.aoc2026.day07;

public class LocationDescriptionParser {

    public static LocationDescription parse(String description) {
        if (description.startsWith("is at"))
            return parseAtDescription(description);
        if (description.startsWith("is between"))
            return parseBetweenDescription(description);
        if (description.contains("from"))
            return parseFromDescription(description);
        throw new IllegalArgumentException("Unexpected description: " + description);
    }

    private static At parseAtDescription(String description) {
        // "is at " length is 6
        String[] values = description.substring(6).split(",");
        return new At(new Coordinates(Integer.parseInt(values[0]), Integer.parseInt(values[1])));
    }

    private static Between parseBetweenDescription(String description) {
        // "is between " length is 11
        String[] locations = description.substring(11).split(" and ");
        return new Between(locations[0], locations[1]);
    }

    private static From parseFromDescription(String description) {
        // "is " length is 3
        String[] parts = description.substring(3).split(" from ");
        String[] values = parts[0].split(",");
        String location = parts[1];
        return new From(Integer.parseInt(values[0]), Integer.parseInt(values[1]), location);
    }

}
