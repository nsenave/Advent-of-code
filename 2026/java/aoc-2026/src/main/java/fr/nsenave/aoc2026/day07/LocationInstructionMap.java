package fr.nsenave.aoc2026.day07;

import java.util.*;

public record LocationInstructionMap(Map<String, LocationDescription> value) {

    public LocationInstructionMap {
        value = Map.copyOf(value);
    }

    public static LocationInstructionMap from(List<LocationInstruction> locationInstructions) {
        Map<String, LocationDescription> map = new HashMap<>();
        Set<String> ambiguousLocationInstructions = new HashSet<>();
        for (LocationInstruction locationInstruction : locationInstructions) {
            String location = locationInstruction.location();
            if (ambiguousLocationInstructions.contains(location))
                continue;
            if (map.containsKey(location)) {
                ambiguousLocationInstructions.add(location);
                map.remove(location);
            } else {
                map.put(location, locationInstruction.description());
            }
        }
        return new LocationInstructionMap(map);
    }

    public Coordinates followInstructions(String location) {
        LocationDescription locationDescription = value.get(location);
        return switch (locationDescription) {
            case At at -> at.coordinates();
            case From from -> {
                Coordinates coords = followInstructions(from.location());
                yield new Coordinates(coords.x() + from.xDistance(), coords.y() + from.yDistance());
            }
            case Between between -> Coordinates.halfway(
                        followInstructions(between.location1()), followInstructions(between.location2()));
        };
    }

}
