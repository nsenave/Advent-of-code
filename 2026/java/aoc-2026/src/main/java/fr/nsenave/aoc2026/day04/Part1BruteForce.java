package fr.nsenave.aoc2026.day04;

/**
 * Brute forcing method iterating on all possible sequences of length 1, then 2, etc.
 */
public class Part1BruteForce implements Part1Solver {

    boolean matches(String sequence, String barcode) {
        for (int i = 0; i < barcode.length(); i ++) {
            char instruction = barcode.charAt(i);
            if (instruction == '?')
                continue;
            char c = sequence.charAt(i % sequence.length());
            if (c != instruction)
                return false;
        }
        return true;
    }

    private static final int MAX_SEQUENCE_ITERATIONS = 10_000_000;

    @Override
    public int shortestSequenceLength(String barcode) {
        SequenceIterator sequenceIterator = new SequenceIterator(MAX_SEQUENCE_ITERATIONS);
        while (sequenceIterator.hasNext()) {
            String sequence = sequenceIterator.next();
            if (matches(sequence, barcode)) {
                return sequence.length();
            }
        }
        throw new IllegalStateException("A match was expected at some point...");
        // If this error happen, consider raising up sequence max iterations.
    }

}
