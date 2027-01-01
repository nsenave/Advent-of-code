package fr.nsenave.aoc2026.day08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

        // Method developed for part 2 should work on part 1
        assertEquals("dceacbed", Day8.solve(
                seedParameters.passwordStart(), seedParameters.passwordLength(), seedParameters.seed()));

        assertEquals("edebcaac", day8.part2(seedParameters));
    }

}
