/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import fr.univartois.butinfo.lensymphony.synthesizer.ComplexNoteSynthesizerDecorator;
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
    
    COMPLEX(new ComplexNoteSynthesizerDecorator(SoundSynthesizer.getInstance(),15));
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

