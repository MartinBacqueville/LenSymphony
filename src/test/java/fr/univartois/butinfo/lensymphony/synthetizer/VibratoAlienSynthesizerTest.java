package fr.univartois.butinfo.lensymphony.synthetizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoAlienSynthesizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the VibratoAlienSynthesizer class
 *
 * @author Léo Morel
 * 
 * @version 1.0.1
 */
class VibratoAlienSynthesizerTest {

    
    static class FakeNote implements Note {
        private final double frequency;
        private final double duration;

        FakeNote(double frequency, double duration) {
            this.frequency = frequency;
            this.duration = duration;
        }
        /**
		 * Gets the frequency of the note.
		 *
		 * @return the frequency in Hz
		 */
        @Override
        public double getFrequency() {
            return frequency;
        }
        
        /**
		 * Gets the duration of the note based on the tempo.
		 * @param tempo the tempo in beats per minute
		 * @return the duration in milliseconds
		 */
		 
        @Override
        public int getDuration(int tempo) {
            return (int) (duration * 1000);
        }
    }

    /** A fake NoteSynthesizer for testing purposes */
    static class FakeNoteSynth implements NoteSynthesizer {
        private final double[] samples;
        boolean called = false;
        
        /** Constructor
		 * @param samples the samples to return when synthesize is called
		 */
        FakeNoteSynth(double[] samples) {
            this.samples = samples;
        }
        /** Synthesize method that marks it as called and returns predefined samples*/
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            called = true;
            return samples;
        }
    }
    
    /** Helper method to create a fake note */
    private Note makeFakeNote() {
        return new FakeNote(440.0, 1.0); 
    }
    
    /*
     * Test that the VibratoAlienSynthesizer correctly delegates to the base synthesizer
     */
    @Test
    void testDelegation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 2.0});
        VibratoAlienSynthesizer alien = new VibratoAlienSynthesizer(base, 0.5, 5.0);

        alien.synthesize(makeFakeNote(), 120, 1.0);

        assertTrue(base.called);
    }
    /*
	 * Test that the VibratoAlienSynthesizer adds variation to the synthesized sound
	 */
    @Test
    void testAlienEffectAddsVariation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.1, 0.1, 0.1, 0.1});
        VibratoAlienSynthesizer alien = new VibratoAlienSynthesizer(base, 1.0, 2.0);

        double[] result = alien.synthesize(makeFakeNote(), 100, 1.0);

        boolean hasVariation = false;
        for (double r : result) {
            if (Math.abs(r - base.samples[0]) > 1e-6) {
                hasVariation = true;
                break;
            }
        }

        assertTrue(hasVariation);
    }
    /*
	 * Test that the speed parameter influences the oscillation frequency
	 * of the vibrato effect
	 * */
    @Test
    void testSpeedInfluencesOscillation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.1, 0.1, 0.1, 0.1, 0.1});
        VibratoAlienSynthesizer slow = new VibratoAlienSynthesizer(base, 1.0, 1.0);
        VibratoAlienSynthesizer fast = new VibratoAlienSynthesizer(base, 1.0, 10.0);

        double[] slowRes = slow.synthesize(makeFakeNote(), 100, 1.0);
        double[] fastRes = fast.synthesize(makeFakeNote(), 100, 1.0);

        int slowChanges = countSignChanges(slowRes);
        int fastChanges = countSignChanges(fastRes);

        assertTrue(fastChanges >= slowChanges);
    }
    
    /*
     * Test that the synthesized samples do not contain NaN or infinite values
     */
    @Test
    void testNoNaNOrInfiniteValues() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.2, 0.2, 0.2, 0.2});
        VibratoAlienSynthesizer alien = new VibratoAlienSynthesizer(base, 0.5, 4.0);

        double[] result = alien.synthesize(makeFakeNote(), 120, 1.0);

        for (double val : result) {
            assertFalse(Double.isNaN(val));
            assertFalse(Double.isInfinite(val));
        }
    }

    private int countSignChanges(double[] data) {
        int count = 0;
        for (int i = 1; i < data.length; i++) {
            if (Math.signum(data[i]) != Math.signum(data[i - 1])) {
                count++;
            }
        }
        return count;
    }
}
