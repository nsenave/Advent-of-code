package fr.nsenave.aoc2026.day04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Part1BruteForceTest {

    @Test
    void testMatchingFunction() {
        var bruteForceSolver = new Part1BruteForce();
        assertTrue(bruteForceSolver.matches("rgbrgbrgbr", "rgbrgbrgbr"));
        assertTrue(bruteForceSolver.matches("rgb", "rgbrgbrgbr"));
        assertTrue(bruteForceSolver.matches("orv", "?rv"));
        assertTrue(bruteForceSolver.matches("vr", "?rv"));
        assertTrue(bruteForceSolver.matches("ovyvo", "o??v???y"));
        assertTrue(bruteForceSolver.matches("bvbg", "??bg?v??"));
        assertTrue(bruteForceSolver.matches("b", "??b?????"));
        assertTrue(bruteForceSolver.matches("r", "???"));
    }

}
