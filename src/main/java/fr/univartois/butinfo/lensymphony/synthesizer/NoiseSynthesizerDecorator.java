package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Random;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Implémentation de la classe NoiseSynthesizerDecorator
 * 
 * @author Léo Morel
 * 
 * @version 0.1.0
 */
public class NoiseSynthesizerDecorator extends NoteSynthesizerDecorator {
	
	/**
	 * niveau de bruit
	 */
	private final double noiseLevel;
	
	/**
	 * init random
	 */
	private final Random random = new Random();
	
	/**
	 * Constructeur NoiseSynthesizerDecorator	
	 * @param decoratedSynthesizer
	 * @param noiseLevel
	 */
	 public NoiseSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer, double noiseLevel) {
	        super(decoratedSynthesizer);
	        this.noiseLevel = noiseLevel;
	    }
	 
	 /**
	  * Synthétise une note et ajoute du bruit blanc à chaque échantillon.
	  */
	@Override
	public double[] synthesize(Note note, int tempo, double volume) {
        double[] baseSound = decoratedSynthesizer.synthesize(note, tempo, volume);
        for (int i = 0; i < baseSound.length; i++) {
            double noise = (random.nextDouble() * 2 - 1) * noiseLevel; // Génère un bruit aléatoire entre -noiseLevel et +noiseLevel
            baseSound[i] += noise;
        }
        return baseSound;
    }
	

}
