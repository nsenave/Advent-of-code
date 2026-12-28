package fr.nsenave.aoc2026.day05;

public class AppendButton implements Button {

    private final int a;

    public AppendButton(int a) {
        this.a = a;
    }

    @Override
    public int press(int value) {
        return value * 10 + a;
    }

}
