package fr.nsenave.aoc2026.day04;

import fr.nsenave.aoc2026.TestResourceHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day4Test {

    @ParameterizedTest
    @MethodSource("part1Implementations")
    void examples(Part1Solver part1Solver) throws IOException {

        assertEquals(3, part1Solver.shortestSequenceLength("rgbrgbrgbr"));
        assertEquals(2, part1Solver.shortestSequenceLength("?rv"));
        assertEquals(5, part1Solver.shortestSequenceLength("o??v???y"));
        assertEquals(4, part1Solver.shortestSequenceLength("??bg?v??"));
        assertEquals(1, part1Solver.shortestSequenceLength("??b?????"));
        assertEquals(1, part1Solver.shortestSequenceLength("???"));

        Day4 day4 = new Day4(part1Solver);
        List<String> example = day4.parseInput(TestResourceHelper.resourcePath("day04-example.txt"));
        assertEquals(16, day4.part1(example));
    }

    static Stream<Arguments> part1Implementations() {
        return Stream.of(
                Arguments.of(new Part1BruteForce()),
                Arguments.of(new Part1Groups())
        );
    }

}
