package fr.nsenave.aoc2026.day08;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.IntStream;

public class Day8 implements Day<SeedParameters, String> {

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
        int n = calculateStepCount(passwordStart, passwordLength, seed);
        StringGenerator stringGenerator = new StringGenerator(seed);
        IntStream.range(0, n).forEach(_ -> stringGenerator.next());
        return stringGenerator.password(passwordStart, passwordLength);
    }

    /**
     * The string has the length of the seed at the start.
     * Then, at each step, 1, then 2, then 3 etc. characters are added.
     * So after n steps, the string length is seed + n(n+1) / 2.
     * The string to be produced must be at least of length passwordStart + passwordLength.
     * The gives the equation: seed + n(n+1) / 2 = passwordStart + passwordLength,
     * which is a second degree equation: n² + n - 2(passwordStart + passwordLength - seed).
     * This method returns its positive solution (+ 1 for int truncation case).
     */
    private static int calculateStepCount(int passwordStart, int passwordLength, String seed) {
        int delta = 1 + 8 * (passwordStart + passwordLength - seed.length());
        return  (1 + (int) Math.sqrt(delta)) / 2;
    }
    // A while condition after each step would have done the job too.

    public static final String PASSWORD_START_PREFIX = "100000000000000";

    private void verify(int passwordStart) {
        BigInteger bigInteger = new BigInteger(PASSWORD_START_PREFIX + String.valueOf(passwordStart));
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("Password start value is too high.");
            // If this happens the code must be reworked with BigInteger instead of Long as some places.
        }
    }

    private long addPrefix(int passwordStart) {
        return Long.parseLong(PASSWORD_START_PREFIX + passwordStart);
    }

    @Override
    public String part2(SeedParameters puzzleInput) {
        String seed = puzzleInput.seed();
        int passwordStart = puzzleInput.passwordStart();
        int passwordLength = puzzleInput.passwordLength();
        verify(passwordStart);
        long newPasswordStart = addPrefix(passwordStart);
        return "";
    }

}
