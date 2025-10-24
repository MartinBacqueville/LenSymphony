package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import java.util.Random;

/**
 * Vibrato Alien Synthesizer
 * 
 * @author Léo Morel
 * 
 * @version 1.0.0
 */
public class VibratoAlienSynthesizer extends NoteSynthesizerDecorator {

    private final double depth; 
    private final double speed; 
    private final Random random = new Random();
    
    /**
     * Constructor
     * @param decoratedSynthesizer
     * @param depth
     * @param speed
     */
    public VibratoAlienSynthesizer(NoteSynthesizer decoratedSynthesizer, double depth, double speed) {
        super(decoratedSynthesizer);
        this.depth = depth;
        this.speed = speed;
    }
    /**
	 * Synthesizes a note with an alien vibrato effect.
	 *
	 * @param note   The note to synthesize.
	 * @param tempo  The tempo in BPM.
	 * @param volume The volume of the note (0.0 to 1.0).
	 * @return An array of audio samples representing the synthesized note with alien vibrato.
	 */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double baseFreq = note.getFrequency();
        double[] base = decoratedSynthesizer.synthesize(note, tempo, volume);
        double[] result = new double[base.length];

        double phase = 0.0;
        double chaosPhase = random.nextDouble() * Math.PI * 2;

        for (int i = 0; i < base.length; i++) {
            double t = i / (double) SAMPLE_RATE;
            double chaotic = Math.tanh(
                    1.2 * Math.sin(2 * Math.PI * 0.25 * t + chaosPhase)
                  + 0.8 * Math.sin(2 * Math.PI * 1.3 * t + chaosPhase * 0.5)
                  + 0.6 * (random.nextDouble() - 0.5)
            );
            double modFreq = baseFreq * (1 + depth * chaotic * Math.sin(2 * Math.PI * (speed * 0.6) * t));
            phase += 2 * Math.PI * modFreq / SAMPLE_RATE;
            if (phase > 2 * Math.PI) phase -= 2 * Math.PI;
            double ampMod = 0.9
                    + 0.4 * Math.sin(2 * Math.PI * (speed * 0.3) * t + chaosPhase)
                    + 0.25 * Math.sin(2 * Math.PI * (speed * 0.6) * t)
                    + 0.1 * chaotic;

            if (random.nextDouble() < 0.0008) {
                ampMod += 0.8; 
            }
            result[i] = Math.sin(phase) * base[i] * ampMod;
        }

        return result;
    }
}
