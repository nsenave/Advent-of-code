package fr.nsenave.aoc2026.day05;

public class MultiplyButton implements Button {

    private final int a;

    public MultiplyButton(int a) {
        this.a = a;
    }

    @Override
    public int press(int value) {
        return value * a;
    }

}
