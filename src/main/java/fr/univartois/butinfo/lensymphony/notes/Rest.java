/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;


/**
 * Le type Rest
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class Rest implements Note {
    /**
     * The value of the rest
     */
    private NoteValue value;
    /**
     * Creates an instance of Rest
     * @param value Value of the rest
     */
    public Rest(NoteValue value) {
        this.value = value;
    }
    /*
     * Returns the value of 0 since a rest doesn't have a frequency
     */
    @Override
    public double getFrequency() {
        return 0;
    }

    /*
     * @return returns the duration of the rest
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }

}

