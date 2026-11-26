package com.louisagareiss.widertstandsrechner;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ResistorCodeTest {

    @Test
    public void ohms_combinesDigitsAndMultiplier() {
        assertEquals(0, ResistorCode.ohms(0, 0, 0, 0));
        assertEquals(470, ResistorCode.ohms(4, 7, 0, 0));
        assertEquals(47_000, ResistorCode.ohms(4, 7, 0, 2));
        assertEquals(999_000_000L, ResistorCode.ohms(9, 9, 9, 6));
    }

    @Test
    public void format_usesOhmKiloAndMega() {
        assertEquals("0 Ohm", ResistorCode.format(0));
        assertEquals("999 Ohm", ResistorCode.format(999));
        assertEquals("1 k Ohm", ResistorCode.format(1_000));
        assertEquals("47 k Ohm", ResistorCode.format(47_000));
        assertEquals("1.2 M Ohm", ResistorCode.format(1_200_000));
        assertEquals("999 M Ohm", ResistorCode.format(999_000_000L));
    }

    @Test
    public void format_matchesExamplesFromAssignment() {
        // Rot-Violett-Gelb-Braun und Rot-Violett-Gelb-Gelb (Aufgabe c)
        assertEquals("2.74 k Ohm", ResistorCode.format(ResistorCode.ohms(2, 7, 4, 1)));
        assertEquals("2.74 M Ohm", ResistorCode.format(ResistorCode.ohms(2, 7, 4, 4)));
    }
}
