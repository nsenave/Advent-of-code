package fr.nsenave.aoc2026.day03;

import java.util.List;

public class TreeArea {

    public static final char TREE = '#';
    public static final char EMPTY = '.';

    private final List<String> values;
    final int n;
    final int m;

    public TreeArea(List<String> values) {
        n = values.size();
        m = values.getFirst().length();
        checkCharacters(values);
        this.values = List.copyOf(values); // unmodifiable copy
    }

    private void checkCharacters(List<String> values) {
        for (String line : values) {
            for (int j = 0; j < line.length(); j ++) {
                char c = line.charAt(j);
                if (!isValid(c))
                    throw new IllegalArgumentException("Invalid character encountered: " + c);
            }
        }
    }

    private boolean isValid(char c) {
        return c == TREE || c == EMPTY;
    }

    public boolean isTree(int i, int j) {
        return this.get(i, j) == TREE;
    }

    public char get(int i, int j) {
        return values.get(i).charAt(j);
    }

}
