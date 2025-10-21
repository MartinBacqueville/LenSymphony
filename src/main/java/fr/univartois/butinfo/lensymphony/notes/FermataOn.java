package fr.univartois.butinfo.lensymphony.notes;

/**
 * The {@code FermataOn} class represents a fermata applied to a note.
 * A fermata extends the duration of a note, usually by about twice its normal length.
 *
 * @author baptiste.dewaele
 * @version 0.1.0
 */
public class FermataOn implements Note {

    /**
     * The note with the fermata applied.
     */
    private final Note decoratedNote;

    /**
     * The duration multiplier for the fermata.
     */
    private static final double FERMATA = 2.0;

    /**
     * Creates a new fermata on the given note.
     *
     * @param note The note to apply the fermata to.
     */
    public FermataOn(Note note) {
        this.decoratedNote = note;
    }

    /**
     * Returns the frequency of the note.
     *
     * @return The frequency of the decorated note.
     */
    @Override
    public double getFrequency() {
        return decoratedNote.getFrequency();
    }

    /**
     * Returns the duration of the note with the fermata applied.
     *
     * @param tempo The tempo used to calculate the duration.
     * @return The extended duration of the note.
     */
    @Override
    public int getDuration(int tempo) {
        return (int) (decoratedNote.getDuration(tempo) * FERMATA);
    }
}
