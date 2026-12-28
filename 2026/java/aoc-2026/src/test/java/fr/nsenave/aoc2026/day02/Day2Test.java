package fr.nsenave.aoc2026.day02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {

    @Test
    void examples() {
        Day2 day2 = new Day2();

        assertEquals(16, day2.part1("obbvb"));
        assertEquals(11, day2.part1("roygbv"));
        assertEquals(30, day2.part1("vbgyor"));
        assertEquals(35, day2.part1("vvvvvv"));
    }

}
