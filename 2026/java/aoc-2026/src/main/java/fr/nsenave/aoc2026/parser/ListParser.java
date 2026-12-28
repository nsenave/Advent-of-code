package fr.nsenave.aoc2026.parser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ListParser<T> {

    private final LineParser<T> lineParser;

    public ListParser(LineParser<T> lineParser) {
        this.lineParser = lineParser;
    }

    public List<T> parseLines(Path inputPath) throws IOException {
        return Files.readAllLines(inputPath).stream()
                .map(lineParser::parseLine)
                .toList();
    }

}
