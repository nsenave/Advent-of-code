package fr.nsenave.aoc2026.day06;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day6Test {

    @Test
    void example() throws IOException {
        Day6 day6 = new Day6();
        InstructionManual instructionManual = day6.parseInput(
                TestResourceHelper.resourcePath("day06-example.txt"));
        assertEquals(6, day6.part1(instructionManual));
    }

}
