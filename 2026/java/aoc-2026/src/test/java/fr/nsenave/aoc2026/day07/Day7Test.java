package fr.nsenave.aoc2026.day07;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class Day7Test {

    @Test
    void example0() {
        LocationInstruction instructionX = LocationInstruction.parse("X is at 123,456");
        assertEquals("X", instructionX.location());
        At descriptionX = assertInstanceOf(At.class, instructionX.description());
        assertEquals(123, descriptionX.coordinates().x());
        assertEquals(456, descriptionX.coordinates().y());

        LocationInstruction instructionY = LocationInstruction.parse("Y is -2,+8 from X");
        assertEquals("Y", instructionY.location());
        From descriptionY = assertInstanceOf(From.class, instructionY.description());
        assertEquals(-2, descriptionY.xDistance());
        assertEquals(8, descriptionY.yDistance());
        assertEquals("X", descriptionY.location());

        LocationInstruction instructionZ = LocationInstruction.parse("Z is between X and Y");
        assertEquals("Z", instructionZ.location());
        Between descriptionZ = assertInstanceOf(Between.class, instructionZ.description());
        assertEquals("X", descriptionZ.location1());
        assertEquals("Y", descriptionZ.location2());

        assertEquals(new Coordinates(122, 460),
                LocationInstructionMap.from(List.of(instructionX, instructionY, instructionZ))
                        .followInstructions("Z"));
    }

    @Test
    void example() {
        List<LocationInstruction> locationInstructions = """
                A is at 10606,13707
                B is +17,-161 from A
                C is -91,+60 from D
                E is at 10379,13888
                G is +0,-0 from H
                SHOVEL is between F and C
                F is at 9960,13817
                D is between E and B""".lines().map(LocationInstruction::parse).toList();
        var locationInstructionMap = LocationInstructionMap.from(locationInstructions);
        Day7 day7 = new Day7();
        assertEquals(new Coordinates(10185, 13797), day7.part1(locationInstructionMap));
    }

}
