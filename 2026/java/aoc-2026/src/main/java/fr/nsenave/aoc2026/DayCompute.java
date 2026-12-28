package fr.nsenave.aoc2026;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;

public class DayCompute<P, A> {

    private final Day<P, A> day;

    public DayCompute(Day<P, A> day) {
        this.day = day;
    }

    public void compute(Path inputPath) throws IOException {
        P puzzleInput = parse(inputPath);
        part1(puzzleInput);
        part2(puzzleInput);
    }

    @SuppressWarnings("all") // for println warnings
    public P parse(Path inputPath) throws IOException {
        IO.println("Parsing input: " + inputPath.getFileName());
        Instant start0 = Instant.now();
        P puzzleInput = day.parseInput(inputPath);
        Instant finish0 = Instant.now();
        IO.println("Input parsed in " + formatDuration(start0, finish0));
        return puzzleInput;
    }

    @SuppressWarnings("all") // for println warnings
    public void part1(P puzzleInput) {
        IO.println("--- Part One ---");
        Instant start1 = Instant.now();
        IO.println("Answer: " + day.part1(puzzleInput));
        Instant finish1 = Instant.now();
        IO.println("Part one computed in " + formatDuration(start1, finish1));
    }

    @SuppressWarnings("all") // for println warnings
    public void part2(P puzzleInput) {
        IO.println("--- Part Two ---");
        Instant start2 = Instant.now();
        IO.println("Answer: " + day.part2(puzzleInput));
        Instant finish2 = Instant.now();
        IO.println("Part two computed in " + formatDuration(start2, finish2));
    }

    private String formatDuration(Instant instantA, Instant instantB) {
        var duration = Duration.between(instantA, instantB);
        long msValue = duration.toMillis();
        return msValue < 1000 ? msValue + " ms" : duration.toSeconds() + " seconds";
    }

}
