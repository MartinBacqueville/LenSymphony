package fr.univartois.butinfo.lensymphony.synthetizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the VibratoSynthesizer class
 *
 * @author Jean-Baptiste Hie
 * 
 * @version 1.0.1
 */
class VibratoSynthesizerTest {

    static class FakeNoteSynth implements NoteSynthesizer {
        private final double[] samples;
        boolean called = false;

        FakeNoteSynth(double[] samples) {
            this.samples = samples;
        }

        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            called = true;
            return samples;
        }
    }
    /**
	 * Test that VibratoSynthesizer correctly delegates to the underlying NoteSynthesizer
	 */
    @Test
    void testDelegation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 2.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 5.0);

        vib.synthesize(null, 120, 1.0);

        assertTrue(base.called);
    }
    /**
     * Test that VibratoSynthesizer adds variation to the synthesized samples
     */
    @Test
    void testVibratoAddsVariation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.0, 0.0, 0.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 1.0, 2.0);

        double[] result = vib.synthesize(null, 100, 1.0);

        boolean hasVariation = false;
        for (double r : result) {
            if (Math.abs(r) > 1e-6) {
                hasVariation = true;
                break;
            }
        }

        assertTrue(hasVariation);
    }
    
    /**
	 * Test that different depth settings affect the amplitude of the vibrato effect
	 */
    @Test
    void testDepthAffectsAmplitude() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.0, 0.0, 0.0});
        VibratoSynthesizer vibLow = new VibratoSynthesizer(base, 0.1, 2.0);
        VibratoSynthesizer vibHigh = new VibratoSynthesizer(base, 1.0, 2.0);

        double[] low = vibLow.synthesize(null, 100, 1.0);
        double[] high = vibHigh.synthesize(null, 100, 1.0);

        double maxLow = 0, maxHigh = 0;
        for (int i = 0; i < low.length; i++) {
            maxLow = Math.max(maxLow, Math.abs(low[i]));
            maxHigh = Math.max(maxHigh, Math.abs(high[i]));
        }

        assertTrue(maxHigh > maxLow);
    }
    /**
     * Test that different speed settings affect the oscillation frequency of the vibrato effect
     */
    @Test
    void testSpeedAffectsOscillation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.0, 0.0, 0.0, 0.0, 0.0});
        VibratoSynthesizer vibSlow = new VibratoSynthesizer(base, 1.0, 1.0);
        VibratoSynthesizer vibFast = new VibratoSynthesizer(base, 1.0, 10.0);

        double[] slow = vibSlow.synthesize(null, 100, 1.0);
        double[] fast = vibFast.synthesize(null, 100, 1.0);
        int changesSlow = countSignChanges(slow);
        int changesFast = countSignChanges(fast);

        assertTrue(changesFast >= changesSlow);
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