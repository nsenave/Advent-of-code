package fr.nsenave.aoc2026.day07;

public record LocationInstruction(String location, LocationDescription description) {

    public static LocationInstruction parse(String inputLine) {
        String[] parts = inputLine.split(" ", 2);
        String location = parts[0];
        String description = parts[1];
        return new LocationInstruction(location, LocationDescriptionParser.parse(description));
    }

}
