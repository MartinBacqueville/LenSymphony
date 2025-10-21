/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Le type StaffTest
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class StaffTest {
    /**
     * The noteFactory that creates the different notes
     */
    AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();
    /**
     * The list of notes in the staff
     */
    List<Note> notes = List.of(
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.E, 5), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.E, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER),
            noteFactory.createRest(NoteValue.QUARTER),

            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.E, 5), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.E, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER),
            noteFactory.createRest(NoteValue.QUARTER),

            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER),
            noteFactory.createNote(NotePitch.of(PitchClass.D, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.B, 4), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.EIGHTH),
            noteFactory.createNote(NotePitch.of(PitchClass.G, 4), NoteValue.HALF));
    
    /**
     * The instrument used in the staff
     */
    private Instrument instrument = Instrument.SYNTHETIC;
    
    /**
     * The staff that will be tested
     */
    private Staff staff = new Staff(notes, instrument);
    
    /**
     * Asserts if the note list is right
     */
    @Test
    void testNoteList() {
        int i = 0;
        for (Note noteStaff : staff) {
            Note noteList=notes.get(i);
            assertEquals(noteList, noteStaff);
            i++;
        }
    }
    /**
     * Asserts if the instrument is right
     */
    @Test
    void testInstrument() {
        assertEquals(instrument, staff.getInstrument());
    }
}

