package fr.univartois.butinfo.lensymphony.notes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The tests for the TiedNote class
 *
 * @author Jean-Baptiste Hie
 *
 * @version 0.1.0
 */
public class TiedNoteTest {
	
	/**
	 * Test getDuration with two tied notes
	 */
    @Test
    void testGetDurationWith2Notes() {
        Note n1 = new Note() {
            public int getDuration(int tempo) { return 100; }
            public double getFrequency() { return 440.0; }
        };
        Note n2 = new Note() {
            public int getDuration(int tempo) { return 200; }
            public double getFrequency() { return 440.0; }
        };

        List<Note> notes = new ArrayList<>();
        notes.add(n1);
        notes.add(n2);

        TiedNote tied = new TiedNote(notes);

        assertEquals(300, tied.getDuration(120), "The total duration should be the sum of the tied notes' durations");
    }
    /**
	 * Test getFrequency returns the frequency of the first note
	 */
    @Test
    void testGetFrequencyFirstNote() {
        Note n1 = new Note() {
            public int getDuration(int tempo) { return 100; }
            public double getFrequency() { return 440.0; }
        };
        Note n2 = new Note() {
            public int getDuration(int tempo) { return 200; }
            public double getFrequency() { return 220.0; }
        };

        List<Note> notes = List.of(n1, n2);
        TiedNote tied = new TiedNote(notes);

        assertEquals(440.0, tied.getFrequency(), "The frequency should be that of the first tied note");
    }
    /**
     * Test adding a note to a TiedNote
     */
    @Test
    void testAddNote() {
        Note n1 = new Note() {
            public int getDuration(int tempo) { return 100; }
            public double getFrequency() { return 440.0; }
        };
        Note n2 = new Note() {
            public int getDuration(int tempo) { return 150; }
            public double getFrequency() { return 440.0; }
        };

        List<Note> notes = new ArrayList<>();
        notes.add(n1);
        TiedNote tied = new TiedNote(notes);

        tied.addNote(n2);

        assertEquals(250, tied.getDuration(100), "After adding a note, the total duration should be updated correctly");
    }
    
    /**
	 * Test TiedNote with an empty list of notes
	 */
    @Test
    void testTiedEmptyNote() {
        List<Note> notes = new ArrayList<>();
        TiedNote tied = new TiedNote(notes);

        assertEquals(0, tied.getDuration(120), "An empty tied note should have a duration of 0");
        assertEquals(0.0, tied.getFrequency(), "An empty tied note should have a frequency of 0.0");
    }
}
