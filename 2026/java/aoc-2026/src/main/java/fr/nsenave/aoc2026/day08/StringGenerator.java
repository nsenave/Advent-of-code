package fr.nsenave.aoc2026.day08;

public class StringGenerator {

    private final StringBuilder stringBuilder;
    private int step = 1;

    public StringGenerator(String seed) {
        stringBuilder = new StringBuilder(seed);
    }

    public void next() {
        String window = stringBuilder.substring(step - 1, step * 2 - 1);
        stringBuilder.append(new StringBuilder(window).reverse());
        step ++;
    }

    public String current() {
        return stringBuilder.toString();
    }

    public String password(int start, int length) {
        return stringBuilder.substring(start - 1, start - 1 + length);
    }

}
