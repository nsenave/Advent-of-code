package fr.nsenave.aoc2026.day08;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.IntStream;

public class Day8 implements Day<SeedParameters, String> {

    @SuppressWarnings("all")
    void main() throws IOException {
        new DayCompute<>(new Day8()).compute(Config.resolveInputPath("day08.txt"));
    }

    @Override
    public SeedParameters parseInput(Path inputFile) throws IOException {
        return parseInput(Files.readString(inputFile));
    }

    public SeedParameters parseInput(String content) {
        List<String> lines = content.lines().toList();
        return new SeedParameters(
                parseSeed(lines.get(0)),
                parsePasswordStart(lines.get(1)),
                parsePasswordLength(lines.get(2))
        );
    }

    private String parseSeed(String line) {
        return line.substring("Seed: ".length());
    }

    private int parsePasswordStart(String line) {
        return Integer.parseInt(line.substring("Password start: ".length()));
    }

    private int parsePasswordLength(String line) {
        return Integer.parseInt(line.substring("Password length: ".length()));
    }

    @Override
    public String part1(SeedParameters puzzleInput) {
        String seed = puzzleInput.seed();
        int passwordStart = puzzleInput.passwordStart();
        int passwordLength = puzzleInput.passwordLength();
        int n = calculateStepCount(passwordStart, passwordLength, seed.length());
        StringGenerator stringGenerator = new StringGenerator(seed);
        IntStream.range(0, n).forEach(_ -> stringGenerator.next());
        return stringGenerator.password(passwordStart, passwordLength);
    }

    /**
     * The string has the length of the seed at the start.
     * Then, at each step, 1, then 2, then 3 etc. characters are added.
     * So after n steps, the string length is: seedLength + n(n+1) / 2.
     * The string to be produced must be at least of length passwordStart + passwordLength.
     * The gives the equation: seed + n(n+1) / 2 = passwordStart + passwordLength,
     * which is a second degree equation: n² + n - 2(passwordStart + passwordLength - seedLength).
     * This method returns its positive solution (+ 1 for int truncation case).
     */
    private static int calculateStepCount(int passwordStart, int passwordLength, int seedLength) {
        int delta = 1 + 8 * (passwordStart + passwordLength - seedLength);
        return  (1 + (int) Math.sqrt(delta)) / 2;
    }
    // A while condition after each step would have done the job too.
    // Yet, this idea is re-used in part 2.

    /** Return the position (1-indexed) at which the sequence begin adding characters at given step. */
    private static long startAt(long step, int seedLength) {
        return seedLength + 1 + (step - 1) * step / 2;
    }

    /** Given a position (1-indexed) in the sequence, returns the step at which the character was added.*/
    private static long rootStepOf(long position, int s) {
        double delta = 1 + 8 * (position - s - 1);
        return  (1 + (long) Math.sqrt(delta)) / 2;
    }

    static String solve(long passwordStart, int passwordLength, String seed) {
        int seedLength = seed.length();
        StringBuilder password = new StringBuilder(passwordLength);
        for (long p = passwordStart; p < passwordStart + passwordLength; p ++) {
            long position = p;
            while (position > seedLength) {
                long step = rootStepOf(position, seedLength);
                long start = startAt(step, seedLength);
                long shift = position - start;
                position = 2 * step - 1 - shift;
            }
            password.append(seed.charAt((int) position - 1));
        }
        return password.toString();
    }

    private static final long LITTLE_SOMETHING = 100000000000000L;

    private long addALittleSomething(int passwordStart) {
        return LITTLE_SOMETHING + passwordStart;
    }

    @Override
    public String part2(SeedParameters puzzleInput) {
        String seed = puzzleInput.seed();
        int passwordStart = puzzleInput.passwordStart();
        int passwordLength = puzzleInput.passwordLength();
        long newPasswordStart = addALittleSomething(passwordStart);
        return solve(newPasswordStart, passwordLength, seed);
    }

}
