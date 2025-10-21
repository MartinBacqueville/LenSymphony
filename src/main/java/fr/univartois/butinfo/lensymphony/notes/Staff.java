/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Le type Staff
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class Staff implements Iterable<Note> {
    /**
     * The list of notes in a staff
     */
    private final List<Note> notes = new ArrayList<>();
    
    /**
     * The instrument used in the staff
     */
    private final Instrument instrument;
    
    /**
     * Creates a new instance of Staff
     * @param notes The list of notes
     * @param instrument The instrument used in the staff
     */
    public Staff(List<Note> notes, Instrument instrument) {
        if (notes != null) {
            this.notes.addAll(notes);
        }
        this.instrument = instrument;
    }
    /*
     * The iterator that iterates the notes
     */
    @Override
    public Iterator<Note> iterator() {
        return notes.iterator();
    }
    /**
     * @return The staff's instrument
     */
    public Instrument getInstrument() {
        return instrument;
    }
}

