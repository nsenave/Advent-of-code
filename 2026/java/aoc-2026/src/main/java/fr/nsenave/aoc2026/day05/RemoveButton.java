package fr.nsenave.aoc2026.day05;

public final class RemoveButton implements Button {

    @Override
    public int press(int value) {
        return value / 10;
    }

}
