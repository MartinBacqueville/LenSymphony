package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Random;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Cymbal Synthesizer
 * 
 * @author Léo Morel
 * 
 * @version 1.0.0
 */
public class CymbalSynthesizer implements NoteSynthesizer {
	
	private static final  NoteSynthesizer INSTANCE = new CymbalSynthesizer();
	
	private static final double ATTACK = 0.01;
    private static final double DECAY = 0.06;

    private final Random random = new Random();
	
	private CymbalSynthesizer() {
    }
	
	/**
     * Returns the single instance of the  SoundSynthesizer.
     *
     * @return the singleton instance of  SoundSynthesizer
     */
	public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
	
	/**
	 * Synthesizes a cymbal sound based on a certain @param note , @param tempo and @param volume
	 */
	@Override
    public double[] synthesize(Note note, int tempo, double volume) {
        if (note.getFrequency() == 0) {
            return new double[0];
        }
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;        
        double[] samples = new double[size];
        for (int i = 0; i < size; i++) {
            double t = i / (double) SAMPLE_RATE;
            double envelope;
            if (t < ATTACK) {
                envelope = t / ATTACK;
            } else {
                envelope = Math.exp((ATTACK - t) / DECAY);
            }
            double randomD = random.nextDouble(-1,1);
            double signal = volume * envelope * randomD * Math.sin(8000 * Math.PI * t);
            samples[i] = signal;
        }
        return samples;
    }

}
