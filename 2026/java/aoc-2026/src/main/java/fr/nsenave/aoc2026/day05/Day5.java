package fr.nsenave.aoc2026.day05;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 implements Day<List<Button>, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day5()).compute(
                Config.resolveInputPath("day05.txt"));
    }

    @Override
    public List<Button> parseInput(Path inputFile) throws IOException {
        return parseInput(Files.readString(inputFile));
    }

    private List<Button> parseInput(String input) {
        return Arrays.stream(input.split(" ")).map(ButtonParser::parse).toList();
    }

    public Set<Integer> reachableNumbers(List<Button> buttons) {
        Set<Integer> numbers = new HashSet<>();
        for (Button button : buttons) {
            int value = button.press(0);
            numbers.add(value);
            for (Button button2 : buttons) {
                int value2 = button2.press(value);
                numbers.add(value);
                for (Button button3 : buttons) {
                    numbers.add(button3.press(value2));
                }
            }
        }
        return numbers;
    }

    @Override
    public Long part1(List<Button> buttons) {
        return reachableNumbers(buttons).stream().mapToLong(Integer::longValue).sum();
    }

    @Override
    public Long part2(List<Button> puzzleInput) {
        return 0L;
    }

}
