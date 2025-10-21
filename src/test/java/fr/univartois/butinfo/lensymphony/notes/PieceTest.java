package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 * The tests for the Piece class
 *
 * @author Léo Morel
 *
 * @version 0.1.0
 */
class PieceTest {
	private AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();
	private Piece piece;
	private Instrument instrument;
	
	/**
	 * Sets up the test environment before each test
	 */
	@BeforeEach
	void setUp() {
		instrument = Instrument.SYNTHETIC;
		piece = new Piece(120);
	}
	/**
	 * Test adding a staff to the piece
	 */
	@Test
	void testAddStaff() {
		List<Note> notes = List.of(
                noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.HALF),
                noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER));
		Staff staff = new Staff(notes, instrument);
		piece.addStaff(staff);
		int count = 0;
		Iterator<Staff> iterator = piece.iterator();
		while (iterator.hasNext()) {
		    iterator.next();
		    count++;
		}
		assertEquals(1, count, "There should be one staff in the piece");
	}
	
	/**
	 * Test getting the tempo of the piece
	 */
	@Test
	void testGetTempo() {
		assert(piece.getTempo() == 120);
	}
	
}
