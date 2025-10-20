package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;

public class BasicNoteFactory implements AbstractNoteFactory {

	@Override
	public Note createRest(NoteValue value) {
		return null;
	}

	@Override
	public Note createNote(NotePitch pitch, NoteValue value) {
		// TODO Auto-generated method stub
		return new MusicNote(pitch,value);
	}

	@Override
	public Note createDottedNote(Note note) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Note createFermataOn(Note note) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Note createTiedNotes(List<Note> notes) {
		// TODO Auto-generated method stub
		return null;
	}

}
