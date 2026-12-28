package fr.nsenave.aoc2026.day02;

import java.util.Iterator;

public class Waypoints implements Iterator<Character> {

    private static final char[] SEQUENCE = {'r', 'o', 'y', 'g', 'b', 'v'};

    private int position = 0;

    @Override
    public boolean hasNext() {
        return true;
    }

    @Override
    public Character next() {
        position ++;
        position %= SEQUENCE.length;
        return current();
    }

    public Character current() {
        return SEQUENCE[position];
    }

}
