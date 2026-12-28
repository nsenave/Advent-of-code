package fr.nsenave.aoc2026.day04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Part1GroupsTest {

    @Test
    void testGroupFunction() {
        var groupsSolver = new Part1Groups();
        assertTrue(groupsSolver.hasNoConflicts("rgbrgbrgbr", 10));
        assertTrue(groupsSolver.hasNoConflicts("rgbrgbrgbr", 3));
        assertTrue(groupsSolver.hasNoConflicts("?rv", 3));
        assertTrue(groupsSolver.hasNoConflicts("?rv", 2));
        assertTrue(groupsSolver.hasNoConflicts("o??v???y", 5));
        assertTrue(groupsSolver.hasNoConflicts("??bg?v??", 4));
        assertTrue(groupsSolver.hasNoConflicts("??b?????", 1));
        assertTrue(groupsSolver.hasNoConflicts("???", 1));
    }

}