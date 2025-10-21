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
     * Crée une nouvelle instance de ComplexNoteSynthesizerDecorator.
     * @param harmonics the number of harmonics
     */
    public ComplexNoteSynthesizerDecorator(int harmonics) {
        super(harmonics);
    }
    
    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
        double[] synthetisedSound = new double[size];
        for(int i=1; i<size;i++) {
            double t = i /(double) SAMPLE_RATE;
            double s=(volume/harmonics)*(Math.sin(2*Math.PI * i * note.getFrequency() * t))/Math.sqrt(i);
            synthetisedSound[i]=s;
        }
        return synthetisedSound;
    }

}

