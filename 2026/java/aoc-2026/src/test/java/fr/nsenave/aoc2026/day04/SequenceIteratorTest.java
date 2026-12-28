package fr.nsenave.aoc2026.day04;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

class SequenceIteratorTest {

    @Test
    void firstTen() {
        SequenceIterator sequenceIterator = new SequenceIterator();
        List<String> sequences = IntStream.range(0, 10).mapToObj(_ -> sequenceIterator.next()).toList();
        assertIterableEquals(List.of("r", "o", "y", "g", "b", "v", "rr", "ro", "ry", "rg"), sequences);
    }

}
