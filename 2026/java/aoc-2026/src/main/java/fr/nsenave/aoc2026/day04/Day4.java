package fr.nsenave.aoc2026.day04;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Day4 implements Day<List<String>, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day4()).compute(
                Config.resolveInputPath("day04.txt"));
    }

    boolean matches(String sequence, String barcode) {
        for (int i = 0; i < barcode.length(); i ++) {
            char instruction = barcode.charAt(i);
            if (instruction == '?')
                continue;
            char c = sequence.charAt(i % sequence.length());
            if (c != instruction)
                return false;
        }
        return true;
    }

    private static final int MAX_SEQUENCE_ITERATIONS = 10_000_000;

    // Brute forcing method iteration on 1 length sequences, then 2 lengths sequences etc.
    int shortestSequenceLength(String barcode) {
        SequenceIterator sequenceIterator = new SequenceIterator(MAX_SEQUENCE_ITERATIONS);
        while (sequenceIterator.hasNext()) {
            String sequence = sequenceIterator.next();
            if (matches(sequence, barcode)) {
                return sequence.length();
            }
        }
        throw new IllegalStateException("A match was expected at some point...");
        // If this error happen, consider raising up sequence max iterations.
    }

    @Override
    public List<String> parseInput(Path inputFile) throws IOException {
        return new ListParser<>(line -> line).parseLines(inputFile);
    }

    @Override
    public Long part1(List<String> barcodes) {
        return barcodes.stream().mapToLong(this::shortestSequenceLength).sum();
    }

    @Override
    public Long part2(List<String> puzzleInput) {
        return 0L;
    }

}
