/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 baptiste.dewaele
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * The tests for the FermataOn class
 *
 * @author Baptiste dewaele
 *
 */
class FermataOnTest {

    /**
     * An instance of a MusicNote
     */
    MusicNote baseNote = new MusicNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
    
    /**
     * An instance of the FermataOn class
     */
    FermataOn fermata = new FermataOn(baseNote);

    /**
     * Asserts if the fermata frequency is the same as the decorated note
     */
    @Test
    void testFermataFrequency() {
        assertEquals(baseNote.getFrequency(), fermata.getFrequency());
    }

    /**
     * Asserts if the fermata duration is doubled
     */
    @Test
    void testFermataDuration() {
        assertEquals(600, fermata.getDuration(100));
    }
}