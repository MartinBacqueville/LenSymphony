
package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A synthesizer that generates triangle waveforms for musical notes.
 *
 * @author Baptiste Dewaele
 *
 * @version 0.1.0
 */
public class TriangleSynthesizer implements NoteSynthesizer {

    private static final NoteSynthesizer INSTANCE = new TriangleSynthesizer();

    /**
     * Private constructor for singleton pattern.
     */
    private TriangleSynthesizer() {
        // No parameters needed anymore.
    }

    /**
     * Returns the singleton instance with fixed parameters.
     *
     * @return The singleton instance.
     */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
    /**
	 * Synthesizes the given note into an array of audio samples using a triangle waveform.
	 *
	 * @param note   The note to synthesize.
	 * @param tempo  The tempo in beats per minute.
	 * @param volume The volume multiplier (0.0 to 1.0).
	 * @return An array of audio samples representing the synthesized note.
	 */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int numSamples = (int) (SAMPLE_RATE * duration / 1000.0);
        double[] samples = new double[numSamples];

        if (note.getFrequency() != 0) {
            for (int sample = 0; sample < numSamples; sample++) {
                double t = sample / (double) SAMPLE_RATE;
                double value = 0.0;

                for (int i = 1; i <= 10; i++) {
                    double amplitude = Math.exp(-5 * (0.5 + 0.3 * i));
                    double frequency = 2000.0 + 800.0 * i;
                    value += amplitude * Math.sin(4 * Math.PI * frequency * t);
                }

                samples[sample] = value * volume;
            }
        } 
        

        return samples;
    }
}
