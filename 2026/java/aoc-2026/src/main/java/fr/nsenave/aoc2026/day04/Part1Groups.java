package fr.nsenave.aoc2026.day04;

public class Part1Groups implements Part1Solver {

    @Override
    public int shortestSequenceLength(String barcode) {
        for (int groupSize = 1; groupSize < barcode.length(); groupSize ++) {
            if (hasNoConflicts(barcode, groupSize))
                return groupSize;
        }
        return barcode.length();
    }

    boolean hasNoConflicts(String barcode, int groupSize) {
        for (int start = 0; start < groupSize; start ++) {
            Character groupColor = null;
            for (int p = start; p < barcode.length(); p += groupSize) {
                char c = barcode.charAt(p);
                if (c == '?')
                    continue;
                if (groupColor == null)
                    groupColor = c;
                if (c != groupColor)
                    return false;
            }
        }
        return true;
    }

}
