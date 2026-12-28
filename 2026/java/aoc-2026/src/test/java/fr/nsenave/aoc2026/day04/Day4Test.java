package fr.nsenave.aoc2026.day04;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Day4Test {

    @Test
    void examples() throws IOException {
        Day4 day4 = new Day4();

        assertTrue(day4.matches("rgbrgbrgbr", "rgbrgbrgbr"));
        assertTrue(day4.matches("rgb", "rgbrgbrgbr"));
        assertTrue(day4.matches("orv", "?rv"));
        assertTrue(day4.matches("vr", "?rv"));
        assertTrue(day4.matches("ovyvo", "o??v???y"));
        assertTrue(day4.matches("bvbg", "??bg?v??"));
        assertTrue(day4.matches("b", "??b?????"));
        assertTrue(day4.matches("r", "???"));

        assertEquals(3, day4.shortestSequenceLength("rgbrgbrgbr"));
        assertEquals(2, day4.shortestSequenceLength("?rv"));
        assertEquals(5, day4.shortestSequenceLength("o??v???y"));
        assertEquals(4, day4.shortestSequenceLength("??bg?v??"));
        assertEquals(1, day4.shortestSequenceLength("??b?????"));
        assertEquals(1, day4.shortestSequenceLength("???"));

        List<String> example = day4.parseInput(TestResourceHelper.resourcePath("day04-example.txt"));
        assertEquals(16, day4.part1(example));
    }

}
