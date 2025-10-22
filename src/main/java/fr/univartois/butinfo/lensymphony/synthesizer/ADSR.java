/**
 * This file is part of the lensymphony project.
 *
 * (c) 2025 baptiste.dewaele
 * All rights reserved.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The {@code ADSR} class represents an ADSR (Attack, Decay, Sustain, Release) envelope
 * applied to a synthesized sound. It is implemented as a decorator for a
 * {@link NoteSynthesizer}, allowing envelope shaping to be applied to the
 * generated waveform.
 * <p>
 * The ADSR envelope controls how the amplitude of a note evolves over time:
 * <ul>
 *   <li><b>Attack</b>: Time it takes for the note to reach its maximum amplitude.</li>
 *   <li><b>Decay</b>: Time it takes for the amplitude to decrease to the sustain level.</li>
 *   <li><b>Sustain</b>: Constant amplitude level maintained while the note is held.</li>
 *   <li><b>Release</b>: Time it takes for the amplitude to fade out after the note ends.</li>
 * </ul>
 * </p>
 *
 * @author baptiste.dewaele
 * @version 0.1.0
 */
public class ADSR extends NoteSynthesizerDecorator {
    
    private final double attack;
    private final double decay;    
    private final double sustain;  
    private final double release; 

    /**
     * Creates a new instance of {@code ADSR}.
     *
     * @param decoratedSynthesizer The NoteSynthesizer to which this ADSR envelope will be applied.
     * @param attack The attack time (in seconds).
     * @param decay The decay time (in seconds).
     * @param sustain The sustain level (between 0 and 1).
     * @param release The release time (in seconds).
     */
    public ADSR(NoteSynthesizer decoratedSynthesizer, double attack, double decay, double sustain, double release) {
        super(decoratedSynthesizer);
        this.attack = attack;
        this.decay = decay;
        this.sustain = sustain;
        this.release = release;
    }

    /**
     * Synthesizes a note using the decorated synthesizer and applies the ADSR envelope
     * to shape the amplitude over time.
     *
     * @param note to be synthesized.
     * @param tempo The tempo (in beats per minute).
     * @param volume The output volume multiplier (between 0 and 1).
     * @return A double array representing the waveform of the synthesized sound.
     *
     * 
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] sound = decoratedSynthesizer.synthesize(note, tempo, volume);
        double duration = note.getDuration(tempo)/1000.0; 

        for (int i = 0; i < sound.length; i++) {
            double t = i / (double) SAMPLE_RATE;
            double v;

            if (t < attack) {   
                v = t / attack; // le volume augmente linéairement 
            } else if (t < attack + decay) {
                v = 1 - ((t - attack) / decay) * (1 - sustain);// plus le temps avance plus on diminue le volume jusqu'a atteindre sustain 
            } else if (t < duration - release) {
                v = sustain;
            } else if (t < duration) {
                v = sustain * (1 - ((t - (duration - release)) / release)); // ca scale la décroissance linéaire de 1 à 0
            } else {
                v = 0;
            }

            sound[i] *= v;
        }

        return sound;
    }

}
