package fr.nsenave.aoc2026.day04;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

class SequenceIteratorTest {

    @Test
    void firstTen() {
        SequenceIterator sequenceIterator = new SequenceIterator(10);
        List<String> sequences = IntStream.range(0, 10).mapToObj(_ -> sequenceIterator.next()).toList();
        assertIterableEquals(List.of("r", "o", "y", "g", "b", "v", "rr", "ro", "ry", "rg"), sequences);
        assertFalse(sequenceIterator.hasNext());
    }

}
