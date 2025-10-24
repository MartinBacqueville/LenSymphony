package fr.univartois.butinfo.lensymphony.notes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link DottedNote}.
 *
 * @author Baptiste Dewaele
 * 
 */
class DottedNoteTest {

    private Note baseNote;
    private DottedNote dottedNote;

    private static class MockNote implements Note {
        private final double frequency;
        private final int duration;

        public MockNote(double frequency, int duration) {
            this.frequency = frequency;
            this.duration = duration;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return duration;
        }
    }
    /**
	 * Sets up the test environment before each test.
	 */
    @BeforeEach
    void setUp() {
        baseNote = new MockNote(440.0, 1000); // 440 Hz, 1000 ms
        dottedNote = new DottedNote(baseNote);
    }
    /**
	 * Tests that the frequency of the dotted note matches the base note.
	 *
	 * */
    @Test
    void testGetFrequency() {
        assertEquals(baseNote.getFrequency(), dottedNote.getFrequency(),
                "The dotted note should have the same frequency as the original note.");
    }
    /**
     * Tests that the duration of the dotted note is 1.5 times the base note duration.
     */
    @Test
    void testGetDuration() {
        int tempo = 120;
        int expected = (int) (baseNote.getDuration(tempo) * 1.5);
        assertEquals(expected, dottedNote.getDuration(tempo),
                "The dotted note duration should be 1.5 times the base note duration.");
    }
    /**
	 * Tests that the duration of the dotted note is correctly calculated for different tempos.
	 */
    @Test
    void testGetDurationWithDifferentTempos() {
        int[] tempos = {60, 90, 120, 200};
        for (int tempo : tempos) {
            int expected = (int) (baseNote.getDuration(tempo) * 1.5);
            assertEquals(expected, dottedNote.getDuration(tempo),
                    "Dotted note duration should always be 1.5× base note duration for any tempo.");
        }
    }
}
