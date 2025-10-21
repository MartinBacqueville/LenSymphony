/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type ComplexNoteSynthesizerDecorator
 *
 * @author marve
 *
 * @version 0.1.0
 */
public class ComplexNoteSynthesizerDecorator extends NoteSynthesizerDecorator {
	/**
     * The number of harmonics
     */
    protected int harmonics;
    /**
     * Crée une nouvelle instance de ComplexNoteSynthesizerDecorator.
     * @param harmonics the number of harmonics
     */
    public ComplexNoteSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer,int harmonics) {
    	super(decoratedSynthesizer);
        this.harmonics = harmonics;
    }
    
    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
    	 double[] synthetisedSound =decoratedSynthesizer.synthesize(note, tempo, volume);
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
        for(int i=0; i<size;i++) {
            double t = i /(double) SAMPLE_RATE;
            double s=0;
            double div = (volume/harmonics);
            for(int j=2;j<=harmonics;j++) {
				s += (Math.sin(2*Math.PI * j * note.getFrequency() * t))/Math.sqrt(j);
			}
            synthetisedSound[i]=s*div;
        }
        
        return synthetisedSound;
    }

}

