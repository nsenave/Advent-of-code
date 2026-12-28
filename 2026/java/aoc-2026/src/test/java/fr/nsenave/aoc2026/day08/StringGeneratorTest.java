package fr.nsenave.aoc2026.day08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringGeneratorTest {

    @Test
    void exampleTest() {
        StringGenerator stringGenerator = new StringGenerator("abcde");

        stringGenerator.next();
        assertEquals("abcdea", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacb", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedc", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaed", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcae", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebca", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebcaaccdebc", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdeb", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccde", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccd", stringGenerator.current());
        stringGenerator.next();
        assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc", stringGenerator.current());

        assertEquals("dceacbed", stringGenerator.password(60, 8));
    }

}
