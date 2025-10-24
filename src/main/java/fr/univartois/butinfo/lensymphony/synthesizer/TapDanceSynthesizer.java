/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 Martin Bacqueville
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Random;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type SnareDrumSynthesizer
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class TapDanceSynthesizer implements NoteSynthesizer {
    /** 
     * The single instance of the SoundSynthesizer. 
     */
    private static final NoteSynthesizer INSTANCE = new TapDanceSynthesizer();

    /**
     * Private constructor to prevent external instantiation.
     * 
     * This enforces the singleton design pattern.
     * 
     */
    private TapDanceSynthesizer() {
    }

    /**
     * Returns the single instance of the  SoundSynthesizer.
     *
     * @return the singleton instance of  SoundSynthesizer
     */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
    /*
     * The synthesize method
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] synthetisedSound =SoundSynthesizer.getInstance().synthesize(note, tempo, volume);
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
        double frequency = note.getFrequency();
        double twopow = 1;
        int n=5;
        for(int i=0; i<size;i++) {
            double t = i /(double) SAMPLE_RATE;
            double s=0;
            for (int j=0; j < n; j++) {
                twopow*=2;
                s+=Math.sin(2*Math.PI*twopow*frequency*t)*Math.exp(-2*j+1);
            }
            synthetisedSound[i] = s*volume*(Math.exp(-3*t)/n);
        }
        return synthetisedSound;
    }

}

