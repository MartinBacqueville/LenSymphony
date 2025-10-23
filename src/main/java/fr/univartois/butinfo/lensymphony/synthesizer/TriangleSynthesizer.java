/**
 * This file is part of the lensymphony project.
 *
 * (c) 2025 [Your Name]
 * All rights reserved.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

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

                samples[sample] = value * volume * 30;
            }
        } else {
            for (int sample = 0; sample < numSamples; sample++) {
                samples[sample] = 0;
            }
        }

        return samples;
    }
}
