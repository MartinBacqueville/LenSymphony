/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;
import java.math.*;
import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The decorator for the harmonics
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public class HarmonicsSynthesizerDecorator extends NoteSynthesizerDecorator {
    /**
     * The number of harmonics
     */
    protected int harmonics;
    /**
     * The value of the current harmonic
     */
    protected IntUnaryOperator h;
    /**
     * The amplitude of the harmonic at instant t
     */
    protected BiFunction<Integer, Double, Double> a;
    /**
     * Crée une nouvelle instance de HarmonicsSynthesizerDecorator.
     * @param decoratedSynthesizer The decorated synthesizer
     * @param harmonics The number of harmonics
     * @param h The value of the current harmonic
     * @param a The amplitude of the harmonic at instant t
     */
    public HarmonicsSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer, int harmonics, IntUnaryOperator h, BiFunction<Integer, Double, Double> a) {
        super(decoratedSynthesizer);
        this.harmonics = harmonics;
        this.h = h;
        this.a = a;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] synthetisedSound =super.synthesize(note, tempo, volume);
        int size = (note.getDuration(tempo)*SAMPLE_RATE)/1000;
        for(int i=0; i<size;i++) {
            double t = i /(double) SAMPLE_RATE;
            double s=0;
            double div = (volume/harmonics);
            for(int j=2;j<=harmonics;j++) {
                s += (Math.sin(2*Math.PI * h.applyAsInt(j) * note.getFrequency() * t)*a.apply(j, t));
            }
            synthetisedSound[i]=s*div;
        }
        
        return synthetisedSound;
    }
    
}

