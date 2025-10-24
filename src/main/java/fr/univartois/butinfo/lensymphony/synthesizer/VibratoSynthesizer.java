package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * synthesises note with a vibrato effect
 * @author Jean-Baptiste Hie
 * 
 * @version 1.0.0
 */
public class VibratoSynthesizer extends NoteSynthesizerDecorator {

    /**
     * vibrato depth
     */
    private final double depth;

    /**
     * vibrato speed (Hz)
     */
    private final double speed;


    /**
     * constructs a VibratoSynthesizer
     *
     * @param decoratedSynthesizer the NoteSynthesizer to decorate
     * @param depth the depth of the vibrato effect
     * @param speed the speed of the vibrato effect in Hz
     * 
     * 
     */
    public VibratoSynthesizer(NoteSynthesizer decoratedSynthesizer,double depth, double speed) {
        super(decoratedSynthesizer);
        this.depth = depth;
        this.speed = speed;
    }
    
	/**
	 * Synthétises a note with a vibrato effect.
	 *
	 * @param note the note to synthetises
	 * @param tempo the tempo in beats per minute
	 * @param volume the volume (0.0 to 1.0)
	 * @return the synthesized audio samples with vibrato effect
	 * 
	 */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] samples = super.synthesize(note, tempo, volume);
        double[] result = new double[samples.length];

        for (int i = 0; i < samples.length; i++) {
            double t = i / (double) SAMPLE_RATE;
            double vibrato = depth * Math.sin(2 * Math.PI * speed * t);
            result[i] = samples[i] + vibrato;
        }

        return result;
    }
}
