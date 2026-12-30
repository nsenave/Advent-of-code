package fr.nsenave.aoc2026.day08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DoingTheMathTest {

    int windowStartAt(int n) {
        return n;
    }

    long passwordStartAt(long seedLength, long n) {
        return seedLength + (n * (n + 1)) / 2;
    }

    @Test
    void foo() {
        int seedLength = 5;
        for (int step = 1; step <= 11; step ++) {
            IO.println("Step %d: %d, %d".formatted(step, windowStartAt(step), passwordStartAt(seedLength, step)));
        }
    }

    @Test
    void jumpsFromThree() {
        int seedLength = 5;
        long current = 3;
        IO.println("Start at: " + current);
        for (int p = 1; p <= 5; p ++) {
            current = passwordStartAt(seedLength, current);
            IO.println("Current: " + current);
        }
    }

    private long solution(long passwordStart, int seedLength) {
        double delta = 1 + 8 * (passwordStart - seedLength);
        return  (-1 + (long) Math.sqrt(delta)) / 2;
    }

    @Test
    void solutionTest() {
        assertEquals(1, solution(6, 5));
        assertEquals(2, solution(8, 5));
        assertEquals(3, solution(11, 5));
        assertEquals(4, solution(15, 5));
        assertEquals(5, solution(20, 5));
        assertEquals(6, solution(26, 5));
        assertEquals(7, solution(33, 5));
        assertEquals(8, solution(41, 5));
        assertEquals(9, solution(50, 5));
        assertEquals(10, solution(60, 5));
        assertEquals(11, solution(71, 5));

        assertEquals(71, solution(2561, 5));
        assertEquals(2561, solution(3280646, 5));
        assertEquals(3280646, solution(5381320728986L, 5));
    }

    @Test
    void jumpsFromEight() {
        int seedLength = 5;
        long current = 8;
        IO.println("Start at: " + current);
        for (int p = 1; p <= 4; p ++) {
            current = passwordStartAt(seedLength, current);
            IO.println("Current: " + current);
        }

        assertEquals(2, solution(8, 5));
        assertEquals(8, solution(41, 5));
        assertEquals(41, solution(866, 5));
        assertEquals(866, solution(375416, 5));
        assertEquals(375416, solution(70468774241L, 5));
    }

    @Test
    void inBetweenTest() {
        int seedLength = 5;
        assertEquals(866, solution(375416, seedLength));
        assertEquals(867, solution(376283, seedLength));
        for (int i = 375416; i < 376283; i ++) {
            assertEquals(866, solution(i, seedLength));
        }
    }

    @Test
    void almostThere() {
        long letsSay = 70468774241L + 10000;//376000;
        int passwordLength = 16;
        int seedLength = 5;
        long step = solution(letsSay, seedLength);
        long chunkStart = passwordStartAt(seedLength, step);
        long nextChunkStart = chunkStart + step + 1;
        if (letsSay + passwordLength >= nextChunkStart)
            throw new IllegalStateException("chunk overflow");
        long lengthToGenerate = letsSay - chunkStart + passwordLength;
        IO.println("Length to generate: " +lengthToGenerate);
        chunkStart = step;
        if (step < lengthToGenerate)
            throw new IllegalStateException("didn't expect that would go that soon"); // wouldn't happen with input
        boolean keepPushing = true;
        IO.println("Reduced value: " + step);
        int jumps = 1;
        while (keepPushing) {
            long reduced = solution(chunkStart, seedLength);
            IO.println("Reduced value: " + reduced);
            if (reduced >= lengthToGenerate) {
                chunkStart = reduced;
                jumps ++;
            }
            else
                keepPushing = false;
        }
        IO.println("Step in the end: " + chunkStart);
        IO.println("Jumps: " + jumps);
    }

}
