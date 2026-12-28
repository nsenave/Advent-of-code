package fr.nsenave.aoc2026.day03;

import fr.nsenave.aoc2026.Day;
import fr.nsenave.aoc2026.DayCompute;
import fr.nsenave.aoc2026.config.Config;
import fr.nsenave.aoc2026.parser.ListParser;

import java.io.IOException;
import java.nio.file.Path;

public class Day3 implements Day<TreeArea, Long> {

    void main() throws IOException {
        new DayCompute<>(new Day3()).compute(
                Config.resolveInputPath("day03.txt"));
    }

    @Override
    public TreeArea parseInput(Path inputFile) throws IOException {
        return new TreeArea(new ListParser<>(line -> line).parseLines(inputFile));
    }

    boolean isTreeSquare(TreeArea treeArea, int i, int j, int squareSize) {
        boolean b = treeArea.isTree(i, j)
                && treeArea.isTree(i, j + squareSize)
                && treeArea.isTree(i + squareSize, j)
                && treeArea.isTree(i + squareSize, j + squareSize);
        return b;
    }

    long countSquares(TreeArea treeArea) {
        long result = 0L;
        for (int i = 0; i < treeArea.n - 1; i ++) {
            for (int j = 0; j < treeArea.m - 1; j ++) {
                int squareSize = 1;
                while (i + squareSize < treeArea.n && j + squareSize < treeArea.m) {
                    if (isTreeSquare(treeArea, i, j, squareSize))
                        result ++;
                    squareSize ++;
                }
            }
        }
        return result;
    }

    @Override
    public Long part1(TreeArea treeArea) {
        return countSquares(treeArea);
    }

    @Override
    public Long part2(TreeArea puzzleInput) {
        return 0L;
    }
}
