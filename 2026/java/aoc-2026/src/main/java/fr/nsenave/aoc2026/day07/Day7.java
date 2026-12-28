package fr.nsenave.aoc2026.day07;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;

public class Day7 implements Day<LocationInstructionMap, Coordinates> {

    void main() throws IOException {
        new DayCompute<>(new Day7()).compute(Config.resolveInputPath("day07.txt"));
    }

    @Override
    public LocationInstructionMap parseInput(Path inputFile) throws IOException {
        return LocationInstructionMap.from(new ListParser<>(LocationInstruction::parse).parseLines(inputFile));
    }

    @Override
    public Coordinates part1(LocationInstructionMap puzzleInput) {
        return puzzleInput.followInstructions("SHOVEL");
    }

    @Override
    public Coordinates part2(LocationInstructionMap puzzleInput) {
        return null;
    }
}
