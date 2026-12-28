package fr.nsenave.aoc2026;

import java.io.IOException;
import java.nio.file.Path;

/**
 * @param <P> Type chosen to hold puzzle input data.
 */
public interface Day<P> {

    P parseInput(Path inputFile) throws IOException;

    Long part1(P puzzleInput);

    Long part2(P puzzleInput);

}
