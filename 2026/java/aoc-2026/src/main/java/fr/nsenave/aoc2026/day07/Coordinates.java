package fr.nsenave.aoc2026.day07;

public record Coordinates(int x, int y) {

    public static Coordinates halfway(Coordinates coords1, Coordinates coords2) {
        int halfwayX = (coords1.x() + coords2.x()) / 2;
        int halfwayY = (coords1.y() + coords2.y()) / 2;
        return new Coordinates(halfwayX, halfwayY);
    }

    /** Matches answer expected format. */
    @SuppressWarnings("all") // IntelliJ generates a warning here, begging to use jspecify / jetbrains annotations
    @Override
    public String toString() {
        return x + "," + y;
    }

}
