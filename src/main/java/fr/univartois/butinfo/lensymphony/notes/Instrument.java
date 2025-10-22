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
import fr.univartois.butinfo.lensymphony.synthesizer.NoiseSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;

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
	
    FLUTE(new VibratoSynthesizer (
    		new NoiseSynthesizerDecorator(
    				new HarmonicsSynthesizerDecorator(
    						new ADSR(SoundSynthesizer.getInstance(),0.09, 0., 1., 0.3), 5,n -> 2 * n - 1,(h, t) -> 1.0 / (3 * h - 1)),0.003),0.01,5));
	
	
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

