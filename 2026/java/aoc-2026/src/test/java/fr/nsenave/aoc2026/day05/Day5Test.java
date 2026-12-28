package fr.nsenave.aoc2026.day05;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day5Test {

    String exampleCombinations = """
            0: (no buttons pushed)
            1: [9][oct][bksp]
            2: [9][/2][/2]
            4: [9][/2]
            5: [9][oct][/2]
            8: [9][*9][bksp]
            9: [9]
            11: [9][oct]
            13: [9][oct][oct]
            36: [9][/2][*9]
            40: [9][*9][/2]
            49: [9][9][/2]
            81: [9][*9]
            89: [9][*9][1->9]
            99: [9][9]
            119: [9][oct][9]
            121: [9][*9][oct]
            143: [9][9][oct]
            729: [9][*9][*9]
            819: [9][*9][9]
            891: [9][9][*9]
            999: [9][9][9]""";

    @Test
    void example() throws IOException {
        Day5 day5 = new Day5();
        List<Button> buttons = day5.parseInput(TestResourceHelper.resourcePath("day05-example.txt"));
        Set<Integer> expected = exampleCombinations.lines()
                .map(line -> Integer.parseInt(line.split(":")[0]))
                .collect(Collectors.toSet());
        assertEquals(expected, day5.reachableNumbers(buttons));
        assertEquals(4268, day5.part1(buttons));
    }

}
