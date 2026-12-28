package fr.nsenave.aoc2026.day05;

public class ReplaceButton implements Button {

    private final int a;
    private final int b;

    public ReplaceButton(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public int press(int value) {
        if (value == 0) {
            return a == 0 ? b : 0;
        }

        int result = 0;
        int position = 1;

        while (value > 0) {
            int digit = value % 10;

            if (digit == a) {
                digit = b;
            }

            result += digit * position;
            position *= 10;
            value /= 10;
        }

        return result;
    }
}
