package fr.nsenave.aoc2026.day06;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LightConnectionsTest {

    @Test
    void instructionsLoadingTest() throws IOException {
        Day6 day6 = new Day6();
        InstructionManual instructionManual = day6.parseInput(
                TestResourceHelper.resourcePath("day06-example.txt"));

        LightConnections lightConnections = LightConnections.from(instructionManual);
        assertEquals(lightConnections.get(1), Set.of(3, 6, 4));
        assertEquals(lightConnections.get(2), Set.of(9, 5));
        assertEquals(lightConnections.get(3), Set.of(1, 8));
        assertEquals(lightConnections.get(4), Set.of(1, 9));
        assertEquals(lightConnections.get(5), Set.of(2, 6, 7));
        assertEquals(lightConnections.get(6), Set.of(1, 9, 5, 8));
        assertEquals(lightConnections.get(7), Set.of(8, 5));
        assertEquals(lightConnections.get(8), Set.of(3, 6, 7));
        assertEquals(lightConnections.get(9), Set.of(4, 6, 2));
    }

}
