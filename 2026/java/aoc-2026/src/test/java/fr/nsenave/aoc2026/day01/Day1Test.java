package fr.nsenave.aoc2026.day01;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day1Test {

    @Test
    void parsingAndExample() throws IOException {
        Day1 day1 = new Day1();
        List<Integer> idNumbers = day1.parseInput(TestResourceHelper.resourcePath("day01-example.txt"));
        assertEquals(57, idNumbers.get(0));
        assertEquals(57, idNumbers.get(1));
        assertEquals(55, idNumbers.get(2));
        assertEquals(76, idNumbers.getLast());

        assertEquals(186276, day1.part1(idNumbers));
    }

}
