package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The BassDrumSynthesizer class is responsible for synthesizing bass drum sounds
 * using a simple algorithm that modulates frequency and applies an exponential decay envelope.
 * 
 * @author Jean-Baptiste Hie
 * @version 1.0.0
 */
public class BassDrumSynthesizer implements NoteSynthesizer {

	/**
	 * Creates an instance of NoteSynthesizer 
	 */
    private static final NoteSynthesizer INSTANCE = new BassDrumSynthesizer();
    public static NoteSynthesizer getInstance() { 
    	return INSTANCE; 
    }
    
    /**
     *  Creates variables F_START, F_END, DECAY 
     */
    private static final double F_START = 60.0;
    private static final double F_END = 40.0;
    private static final double DECAY = 5.0;

    /**
     * Computes the audio samples for a given note.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level for the note (0.0 to 1.0).
     *
     * @return An array of audio sample representing the synthesized note for the BassDrum.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
        double[] samples = new double[size];
        if (note.getFrequency() == 0) {
        	return samples;
    	}	
        for (int i = 0; i < size; i++) {
            double t = i / (double) SAMPLE_RATE;
            double f = F_START + (t * (F_END - F_START)) / size;
            double envelope = Math.exp(-DECAY * t);
            samples[i] = volume * envelope * Math.sin(2 * Math.PI * f * t);
        }

        return samples;
    }
}
