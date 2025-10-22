/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type NoteSynthesizerDecorator
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public abstract class NoteSynthesizerDecorator implements NoteSynthesizer {
    protected NoteSynthesizer decoratedSynthesizer;
    /**
     * Creates a new instance of NotSynthesizerDecorator
     * @param harmonics The number of harmonics
     */
    protected NoteSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer) {
		this.decoratedSynthesizer = decoratedSynthesizer;
    	
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        return decoratedSynthesizer.synthesize(note, tempo, volume);
    }
    
}

