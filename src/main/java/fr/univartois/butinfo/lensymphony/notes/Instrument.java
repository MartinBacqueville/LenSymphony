/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import fr.univartois.butinfo.lensymphony.synthesizer.ADSR;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexNoteSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;

/**
 * The Instruments enumeration
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
public enum Instrument {
    /**
     * An instrument that represents a synthetic sound
     */
    SYNTHETIC(SoundSynthesizer.getInstance()),
    
    COMPLEX(new ComplexNoteSynthesizerDecorator(SoundSynthesizer.getInstance(),15)),

    PIANO(new ADSR(new HarmonicsSynthesizerDecorator(SoundSynthesizer.getInstance(), 10, (j) -> j, (j,t) -> Math.exp((-2)*j*t)/j), 0.01, 0.3, 0.2, 0.5)),
    GUITAR(new ADSR(new HarmonicsSynthesizerDecorator(SoundSynthesizer.getInstance(), 8, (j) -> j, (j,t) -> 1.5/j), 0.008, 0.05, 0.2, 2.5)),
    VIOLIN(new ADSR(new HarmonicsSynthesizerDecorator(SoundSynthesizer.getInstance(), 8, (j) -> j, (j,t) -> 1.5/j), 0.008, 0.05, 0.2, 2.5)),
    HARP(new HarmonicsSynthesizerDecorator(
            new ADSR(SoundSynthesizer.getInstance(), 0.2, 0.3, 0.8, 0.7),
            6,
            i -> i,
            (i, t) -> Math.exp(-3 * t) / (i + 1)
            ));
    /**
     * The synthetiser
     */
    private NoteSynthesizer synth;
    /**
     * Creates a new instance of Instrument
     * @param synth The synthetizer
     */
    Instrument(NoteSynthesizer synth) {
        this.synth = synth;
    }
    /**
	 * @return The instrument's synthesizer
	 */
    public NoteSynthesizer getSynthesizer() {
        return synth;
    }
}

