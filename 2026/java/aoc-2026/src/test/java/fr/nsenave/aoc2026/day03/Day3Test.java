package fr.nsenave.aoc2026.day03;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Test {

    List<String> examples1 = List.of(
            """
                    #...#
                    .....
                    .....
                    .....
                    #...#""",
            """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....""",
            """
                    .....
                    .....
                    .##..
                    .##..
                    .....""",
            """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#"""
    );

    List<String> examples2 = List.of(
            """
                    #..#
                    .##.
                    .##.
                    #..#""",
            """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#""",
            """
                    #...#..
                    .......
                    ..#...#
                    .......
                    #...#..
                    .......
                    ..#...#""",
            """
                    .##..
                    .##.#
                    .....
                    #.##.
                    ..##."""
    );

    String example3 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#""";

    String example4 = """
            #####
            #####
            #####
            #####
            #####""";

    private static TreeArea parseFromString(String example) {
        return new TreeArea(Arrays.asList(example.split("\n")));
    }

    @Test
    void examples() {
        Day3 day3 = new Day3();

        assertEquals(1, day3.part1(parseFromString(examples1.get(0))));
        assertEquals(1, day3.part1(parseFromString(examples1.get(1))));
        assertEquals(1, day3.part1(parseFromString(examples1.get(2))));
        assertEquals(1, day3.part1(parseFromString(examples1.get(3))));
        assertEquals(2, day3.part1(parseFromString(examples2.get(0))));
        assertEquals(2, day3.part1(parseFromString(examples2.get(1))));
        assertEquals(2, day3.part1(parseFromString(examples2.get(2))));
        assertEquals(2, day3.part1(parseFromString(examples2.get(3))));
        assertEquals(5, day3.part1(parseFromString(example3)));
        assertEquals(30, day3.part1(parseFromString(example4)));
    }

}
