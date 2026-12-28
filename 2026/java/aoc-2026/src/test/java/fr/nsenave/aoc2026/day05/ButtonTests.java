package fr.nsenave.aoc2026.day05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ButtonTests {

    /*
    [A]: When pressed, appends A to the displayed value.
    (If the displayed value was 0, it is replaced with A instead.)
    So, if the screen currently shows 0, pushing [3] once would change the value to 3,
    and pushing it a second time would change the value to 33.
     */

    @Test
    void appendButtonTest() {
        Button appendButton = assertInstanceOf(AppendButton.class, ButtonParser.parse("[3]"));
        assertEquals(3, appendButton.press(0));
        assertEquals(33, appendButton.press(3));
    }

    /*
    [*A]: When pressed, multiplies the displayed value by A.
    If the screen currently shows 0, pushing [*11] once would leave the value as 0;
    if the screen currently shows 123, pushing [*11] would change the value to 1353.
     */

    @Test
    void multiplyButtonTest() {
        Button multiplyButton = assertInstanceOf(MultiplyButton.class, ButtonParser.parse("[*11]"));
        assertEquals(0, multiplyButton.press(0));
        assertEquals(1353, multiplyButton.press(123));
    }

    /*
    [/A]: When pressed, divides the displayed value by A, rounded down.
    If the screen currently shows 118, pushing [/7] would change the value to 16;
    pushing [/7] again would change the value to 2.
     */

    @Test
    void divideButtonTest() {
        Button divideButton = assertInstanceOf(DivideButton.class, ButtonParser.parse("[/7]"));
        assertEquals(16, divideButton.press(118));
        assertEquals(2, divideButton.press(16));
    }

    /*
    [A->B]: When pressed, replaces all instances of A in the displayed value with B.
    If the screen currently shows 101, pushing [1->8] would change the value to 808.
    If the screen currently shows 0, pushing [0->8] would change the value to 8.
     */

    @Test
    void replaceButtonTest() {
        Button replaceButton = assertInstanceOf(ReplaceButton.class, ButtonParser.parse("[1->8]"));
        assertEquals(808, replaceButton.press(101));
        assertEquals(8, ButtonParser.parse("[0->8]").press(0));
    }

    /*
    [oct]: When pressed, replaces the displayed value with the digits of its octal representation.
    If the screen currently shows 123, pushing [oct] would change the value to 173;
    pushing [oct] a second time would change the value to 255.
     */

    @Test
    void octalButtonTest() {
        Button octalButton = assertInstanceOf(OctalButton.class, ButtonParser.parse("[oct]"));
        assertEquals(173, octalButton.press(123));
        assertEquals(255, octalButton.press(173));
    }

    /*
    [bksp]: When pressed, removes the rightmost digit of the displayed value.
    (If the displayed value only had one digit, the value becomes 0 instead.)
    If the screen currently shows 26, pushing [bksp] would change the value to 2;
    pushing [bksp] a second time would change the value to 0, and pushing [bksp] again would leave the value as 0.
     */

    @Test
    void removeButtonTest() {
        Button removeButton = assertInstanceOf(RemoveButton.class, ButtonParser.parse("[bksp]"));
        assertEquals(2, removeButton.press(26));
        assertEquals(0, removeButton.press(2));
        assertEquals(0, removeButton.press(0));
    }

}
