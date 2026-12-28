package fr.nsenave.aoc2026.day06;

import java.util.*;

public record InstructionManual(List<Instruction> instructions) {

    public InstructionManual {
        instructions = List.copyOf(instructions); // defensive immutable copy
    }

}
