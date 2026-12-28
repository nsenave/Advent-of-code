package fr.nsenave.aoc2026.day01;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Day1 implements Day<List<Integer>, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day1()).compute(
                Config.resolveInputPath("day01.txt"));
    }

    @Override
    public List<Integer> parseInput(Path inputFile) throws IOException {
        return new ListParser<>(Integer::valueOf).parseLines(inputFile);
    }

    @Override
    public Long part1(List<Integer> idNumbers) {
        Map<Integer, Integer> occurrences = new HashMap<>();
        for (Integer idNumber : idNumbers) {
            if (! occurrences.containsKey(idNumber)) {
                occurrences.put(idNumber, 1);
            } else {
                occurrences.put(idNumber, occurrences.get(idNumber) + 1);
            }
        }
        Long result = 1L;
        for (int k = 0; k < 3; k ++) {
            result *= popMostCommonId(occurrences);
        }
        return result;
    }

    private Integer popMostCommonId(Map<Integer, Integer> occurrences) {
        Integer mostCommonId = null;
        Integer currentMax = 0;
        for (Integer idNumber : occurrences.keySet()) {
            Integer value = occurrences.get(idNumber);
            if (value > currentMax) {
                currentMax = value;
                mostCommonId = idNumber;
            }
        }
        occurrences.remove(mostCommonId);
        return mostCommonId;
    }

    @Override
    public Long part2(List<Integer> puzzleInput) {
        return 0L;
    }

}
