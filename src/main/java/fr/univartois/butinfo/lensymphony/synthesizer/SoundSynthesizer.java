package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Sound Synthesizer class implementing the NoteSynthesizer interface
 * made to make a pure sound
 * 
 * @author Léo Morel
 * 
 * @version 1.0.1
 */
public class SoundSynthesizer implements NoteSynthesizer {

    /** 
     * The single instance of the SoundSynthesizer. 
     */
    private static final NoteSynthesizer INSTANCE = new SoundSynthesizer();

    /**
     * Private constructor to prevent external instantiation.
     * 
     * This enforces the singleton design pattern.
     * 
     */
    private SoundSynthesizer() {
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
	 * Synthesizes a sound based of a certain @param note , @param tempo and @param volume
	 * returns an audio signal in the form of an array of sample values
	 * represents a pure sinusoidal wave that represents its frequency
	 * @author Léo Morel
	 * 
	 */
	@Override
	public double[] synthesize(Note note, int tempo, double volume) {
		int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
		double[] synthetisedSound = new double[size];
		for(int i=0; i<size;i++) {
			double t = i /(double) SAMPLE_RATE;
			double s=volume*Math.sin(2*Math.PI * note.getFrequency() * t);
			synthetisedSound[i]=s;
		}
		return synthetisedSound;
	}
}
