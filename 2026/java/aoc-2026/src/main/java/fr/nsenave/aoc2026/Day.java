package fr.nsenave.aoc2026;

import java.io.IOException;
import java.nio.file.Path;

/**
 * @param <P> Type chosen to hold puzzle input data.
 * @param <A> Answer type.
 */
public interface Day<P, A> {

    P parseInput(Path inputFile) throws IOException;

    A part1(P puzzleInput);

    A part2(P puzzleInput);

}
