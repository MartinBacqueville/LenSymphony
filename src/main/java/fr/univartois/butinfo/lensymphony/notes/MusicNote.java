/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;


/**
 * Le type MusicNote
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class MusicNote implements Note {
    /**
     * The note's pitch
     */
    private NotePitch pitch;
    /**
     * The note's value
     */
    private NoteValue value;
    /**
     * Creates an instance of MusicNote
     * @param pitch The note's pitch
     * @param value The note's value
     */
    public MusicNote(NotePitch pitch, NoteValue value) {
        this.pitch = pitch;
        this.value = value;
    }
    /*
     * @return returns the note's frequency
     */
    @Override
    public double getFrequency() {
        return pitch.frequency();
    }

    /*
     * @return returns the note's duration
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }

}

