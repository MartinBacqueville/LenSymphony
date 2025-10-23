package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
/**
 * Synthétiseur de Tuba
 * 
 * @author Léo Morel
 * 
 * @version 1.0.0
 */
public class TubaSynthesizer implements NoteSynthesizer {

    private static final NoteSynthesizer INSTANCE = new TubaSynthesizer();

    private static final double ATTACK = 0.1;   
    private static final double DECAY = 0.8;   
    private static final double VIBRATO_RATE = 2.0;   
    private static final double VIBRATO_DEPTH = 0.002; 
    
    
    private TubaSynthesizer() {}
    
    /**
     * Returns the single instance of the  TubaSynthesizer.
     *
     * @return the singleton instance of  TubaSynthesizer
     */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
    /**
	 * Synthesizes a tuba sound based on a certain @param note , @param tempo and @param volume
	 */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        if (note.getFrequency() == 0) {
            return new double[0];
        }
        int size = (note.getDuration(tempo) * SAMPLE_RATE) / 1000;
        double[] samples = new double[size];
        for (int i = 0; i < size; i++) {
            double t = i / (double) SAMPLE_RATE;
            double envelope;
            if (t < ATTACK) {
                envelope = t / ATTACK;
            } else {
                envelope = Math.exp(-(t - ATTACK) / DECAY);
            }
            double vibrato = Math.sin(2 * Math.PI * VIBRATO_RATE * t) * VIBRATO_DEPTH;
            double fundamental = Math.sin(2 * Math.PI * note.getFrequency() * (1 + vibrato) * t);
            double harmonic1 = 0.5 * Math.sin(2 * Math.PI * note.getFrequency() * 2 * (1 + vibrato) * t);
            double harmonic2 = 0.2 * Math.sin(2 * Math.PI * note.getFrequency() * 3 * (1 + vibrato) * t);
            double signal = fundamental + harmonic1 + harmonic2;
            samples[i] = volume * 1.2 * envelope * signal;
        }
        return samples;
    }
}
