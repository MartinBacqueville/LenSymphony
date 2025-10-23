/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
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
public class SnareDrumSynthesizer implements NoteSynthesizer {
    /** 
     * The single instance of the SoundSynthesizer. 
     */
    private static final NoteSynthesizer INSTANCE = new SnareDrumSynthesizer();

    /**
     * Private constructor to prevent external instantiation.
     * 
     * This enforces the singleton design pattern.
     * 
     */
    private SnareDrumSynthesizer() {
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
        if (frequency != 0) {

            double a = 0.01;
            double et;
            for(int i=0; i<size;i++) {
                double r = new Random().nextDouble(-1,1);
                double t = i /(double) SAMPLE_RATE;
                if (t<a) {
                    et=t/a;
                } else {
                    et = Math.exp(15*(a-t));
                }
                double s=volume*et*r;
                synthetisedSound[i] = s;
            }
        } else {
            for(int i = 0; i<size; i++) {
                synthetisedSound[i] = 0;
            }
        }
        return synthetisedSound;
    }

}

