package fr.nsenave.aoc2026.day02;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 implements Day<String, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day2()).compute(
                Config.resolveInputPath("day02.txt"));
    }

    @Override
    public String parseInput(Path inputFile) throws IOException {
        return Files.readString(inputFile);
    }

    /** Returns the distance traveled resulting from the execution of the instruction. */
    private int apply(char instruction, Waypoints waypoints) {
        int distance = 0;
        do {
            distance ++;
        } while (waypoints.next() != instruction);
        return distance;
    }

    @Override
    public Long part1(String program) {
        long totalDistance = 0;
        Waypoints waypoints = new Waypoints();
        for (int i = 0; i < program.length(); i ++) {
            char instruction = program.charAt(i);
            totalDistance += apply(instruction, waypoints);
        }
        return totalDistance;
    }

    @Override
    public Long part2(String puzzleInput) {
        return 0L;
    }
}
