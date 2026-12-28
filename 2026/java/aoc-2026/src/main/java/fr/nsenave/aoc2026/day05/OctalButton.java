package fr.nsenave.aoc2026.day05;

public class OctalButton implements Button {

    @Override
    public int press(int value) {
        int result = 0;
        int position = 1;
        while (value > 0) {
            result += (value % 8) * position;
            position *= 10;
            value /= 8;
        }
        return result;
    }

}
