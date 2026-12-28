package fr.nsenave.aoc2026.day04;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Day4 implements Day<List<String>, Long> {

    private final static boolean benchmark = false;

    @SuppressWarnings("all") // println
    static void main() throws IOException {
        var implem1 = new DayCompute<>(new Day4(new Part1BruteForce()));
        var implem2 = new DayCompute<>(new Day4(new Part1Groups()));

        var barcodes = implem2.parse(Config.resolveInputPath("day04.txt"));

        if (benchmark) {
            IO.println("=== Brute force solution ===");
            implem1.part1(barcodes); // computes in seconds
            IO.println("=== Groups solution ===");
        }
        implem2.part1(barcodes); // computes in milli seconds

        implem2.part2(barcodes);
    }

    private final Part1Solver part1Solver;

    public Day4(Part1Solver part1Solver) {
        this.part1Solver = part1Solver;
    }

    @Override
    public List<String> parseInput(Path inputFile) throws IOException {
        return new ListParser<>(line -> line).parseLines(inputFile);
    }

    @Override
    public Long part1(List<String> barcodes) {
        return barcodes.stream().mapToLong(part1Solver::shortestSequenceLength).sum();
    }

    @Override
    public Long part2(List<String> puzzleInput) {
        return 0L;
    }

}
