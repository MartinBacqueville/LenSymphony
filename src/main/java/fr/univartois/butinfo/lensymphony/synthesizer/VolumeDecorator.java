package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The {@code VolumeDecorator} class is a decorator that adjusts the volume
 * of a synthesized sound by multiplying the amplitude by a volume factor.
 *
 * @author Baptiste Dewaele
 * @version 0.1.0
 */
public class VolumeDecorator extends NoteSynthesizerDecorator {

    /**
     * The volume multiplier.
     */
    private final double volumeMultiplier;

    /**
     * Creates a new VolumeDecorator.
     *
     * @param decoratedSynthesizer The NoteSynthesizer to decorate.
     * @param volumeMultiplier The volume multiplier factor.
     */
    public VolumeDecorator(NoteSynthesizer decoratedSynthesizer, double volumeMultiplier) {
        super(decoratedSynthesizer);
        this.volumeMultiplier = volumeMultiplier;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {

        double[] sound = decoratedSynthesizer.synthesize(note, tempo, volume);
        for (int i = 0; i < sound.length; i++) {
            sound[i] *= volumeMultiplier;
        }

        return sound;
    }
}