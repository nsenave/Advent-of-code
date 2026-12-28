package fr.nsenave.aoc2026.day06;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;

public class Day6 implements Day<InstructionManual, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day6()).compute(
                Config.resolveInputPath("day06.txt"));
    }

    @Override
    public InstructionManual parseInput(Path inputFile) throws IOException {
        return new InstructionManual(new ListParser<>(Instruction::from).parseLines(inputFile));
    }

    @Override
    public Long part1(InstructionManual instructionManual) {
        LightConnections lightConnections = LightConnections.from(instructionManual);
        while (lightConnections.size() > 1) {
            int minConnections = lightConnections.leastConnectionCount();
            lightConnections.removeLights(minConnections);
        }
        return (long) lightConnections.getLastRemaining();
    }

    @Override
    public Long part2(InstructionManual puzzleInput) {
        return 0L;
    }

}
