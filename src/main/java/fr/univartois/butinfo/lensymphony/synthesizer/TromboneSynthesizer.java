package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Trombone Synthesizer
 * 
 * @author Léo Morel
 * 
 * @version 1.0.0
 */
public class TromboneSynthesizer implements NoteSynthesizer {

    private static final NoteSynthesizer INSTANCE = new TromboneSynthesizer();

    private static final double ATTACK = 0.05;  
    private static final double DECAY = 0.3;     
    private static final double VIBRATO_RATE = 5.0;   
    private static final double VIBRATO_DEPTH = 0.003; 

    private TromboneSynthesizer() {}
    /**
	 * Returns the single instance of the  TromboneSynthesizer.
	 *
	 * @return the singleton instance of  TromboneSynthesizer
	 */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
    
    /**
	 * Synthesizes a trombone sound based on a certain @param note , @param tempo and @param volume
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
            double envelope = t < ATTACK ? t / ATTACK : Math.exp(-(t - ATTACK) / DECAY);
            double vibrato = Math.sin(2 * Math.PI * VIBRATO_RATE * t) * VIBRATO_DEPTH;
            double signal = Math.sin(2 * Math.PI * note.getFrequency() * (1 + vibrato) * t);
            samples[i] = volume * envelope * signal;
        }

        return samples;
    }
}
