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
class RestTest {
    /**
     * An instance of the MusicNote class
     */
    Rest rest = new Rest(NoteValue.EIGHTH);
    /**
     * Asserts if the note duration is right
     */
    @Test
    void testNoteDuration() {
        assertEquals(300,rest.getDuration(100));
    }
}
