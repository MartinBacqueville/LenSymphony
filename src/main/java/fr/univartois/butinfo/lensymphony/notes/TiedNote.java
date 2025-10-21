package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.List;

public class TiedNote implements Note {
	/**
	 * The list of tied notes
	 */
    private final List<Note> tied = new ArrayList<>();

	/**
	 * Creates an instance of TiedNote
	 * 
	 * @param notes The list of notes to tie
	 */
    public TiedNote(List<Note> notes) {
       tied.addAll(notes);
    }

	/**
	 * Adds a note to the tied notes
	 * 
	 * @param note The note to add
	 */
    public void addNote(Note note) {
        tied.add(note);
    }

	/*
	 * Returns the total duration of the tied notes
	 */
    @Override
    public int getDuration(int tempo) {
        int total = 0;
        for (Note note : tied) {
            total += note.getDuration(tempo);
        }
        return total;
    }

	/*
	 * Returns the frequency of the first note
	 */
    @Override
    public double getFrequency() {
        return tied.isEmpty() ? 0.0 : tied.get(0).getFrequency();
    }
}