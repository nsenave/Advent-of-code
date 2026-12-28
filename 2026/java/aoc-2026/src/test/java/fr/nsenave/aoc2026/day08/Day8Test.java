package fr.nsenave.aoc2026.day08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day8Test {

    @Test
    void example() {
        Day8 day8 = new Day8();

        SeedParameters seedParameters = day8.parseInput("""
                Seed: abcde
                Password start: 60
                Password length: 8""");
        assertEquals("abcde", seedParameters.seed());
        assertEquals(60, seedParameters.passwordStart());
        assertEquals(8, seedParameters.passwordLength());

        assertEquals("dceacbed", day8.part1(seedParameters));
    }

}
