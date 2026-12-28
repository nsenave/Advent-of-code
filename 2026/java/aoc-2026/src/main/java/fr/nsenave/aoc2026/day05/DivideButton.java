package fr.nsenave.aoc2026.day05;

public class DivideButton implements Button {

    private final int a;

    public DivideButton(int a) {
        this.a = a;
    }

    @Override
    public int press(int value) {
        return value / a;
    }

}
