package fr.nsenave.aoc2026.day04;

import java.util.Iterator;

public class SequenceIterator implements Iterator<String> {

    private static final char[] COLORS = {'r', 'o', 'y', 'g', 'b', 'v'};

    private final int maxIterations;
    private int iterations = 0;
    private int current = 0;
    private int currentLength = 1;

    public SequenceIterator(int maxIterations) {
        this.maxIterations = maxIterations;
    }

    @Override
    public boolean hasNext() {
        return iterations < maxIterations;
    }

    @Override
    public String next() {
        String sequence = currentSequence();
        current ++;
        if (current == (Math.powExact(COLORS.length, currentLength))) {
            current = 0;
            currentLength ++;
        }
        iterations ++;
        return sequence;
    }

    private static String formatWithLeadingZeros(String value, int length) {
        StringBuilder valueBuilder = new StringBuilder(value);
        while (valueBuilder.length() < length) {
            valueBuilder.insert(0, "0");
        }
        value = valueBuilder.toString();
        return value;
    }

    String currentSequence() {
        String indexes = formatWithLeadingZeros(Integer.toString(current, COLORS.length), currentLength);
        StringBuilder sequence = new StringBuilder();
        for (int i = 0; i < indexes.length(); i ++) {
            sequence.append(COLORS[Character.getNumericValue(indexes.charAt(i))]);
        }
        return sequence.toString();
    }
}
