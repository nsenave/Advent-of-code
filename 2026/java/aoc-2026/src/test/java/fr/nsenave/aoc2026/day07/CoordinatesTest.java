package fr.nsenave.aoc2026.day07;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoordinatesTest {

    @Test
    void halfwayTest() {
        Coordinates coords1 = new Coordinates(123, 456);
        Coordinates coords2 = new Coordinates(121, 464);
        Coordinates result = Coordinates.halfway(coords1, coords2);
        assertEquals(122, result.x());
        assertEquals(460, result.y());
    }

}
