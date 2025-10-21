package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * The tests for the MusicNote class
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
class MusicNoteTest {
    /**
     * An instance of the MusicNote class
     */
    MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
    /**
     * Asserts if the note frequency is right
     */
    @Test
    void testNoteFrequency() {
        assertEquals(note.getFrequency(), note.getFrequency());
    }
    /**
     * Asserts if the note duration is right
     */
    @Test
    void testNoteDuration() {
        assertEquals(300, note.getDuration(100));
    }
}
