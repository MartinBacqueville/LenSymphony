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
    void testSynthesizeDelegatesToBaseSynth() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 2.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 5.0);

        vib.synthesize(null, 120, 1.0);

        assertTrue(base.called);
<<<<<<< HEAD
=======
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
>>>>>>> 6146dbbe6c54afca1f713e691e24cc35f78f5818
    }
    /**
     * Test that different speed settings affect the oscillation frequency of the vibrato effect
     */
    @Test
    void testVibratoAddsVariation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.0, 0.0, 0.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 1.0, 1.0);

<<<<<<< HEAD
        double[] result = vib.synthesize(null, 100, 1.0);

        // Vérifie que le vibrato est bien ajouté
        assertEquals(0.0, result[0], 1e-9);
        assertEquals(Math.sin(2 * Math.PI * 1 * 1.0), result[1], 1e-9);
        assertEquals(Math.sin(2 * Math.PI * 1 * 2.0), result[2], 1e-9);
=======
        double[] slow = vibSlow.synthesize(null, 100, 1.0);
        double[] fast = vibFast.synthesize(null, 100, 1.0);
        int changesSlow = countSignChanges(slow);
        int changesFast = countSignChanges(fast);

        assertTrue(changesFast >= changesSlow);
>>>>>>> 6146dbbe6c54afca1f713e691e24cc35f78f5818
    }

    @Test
    void testDepthAndSpeedAffectOutput() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 1.0, 1.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 2.0);

        double[] result = vib.synthesize(null, 100, 1.0);

        // Doit osciller autour de 1.0
        for (double r : result) {
            assertTrue(r >= 0.5 && r <= 1.5);
        }
    }
}
