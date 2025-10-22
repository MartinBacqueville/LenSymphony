package fr.univartois.butinfo.lensymphony.synthetizer;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;

import static org.junit.jupiter.api.Assertions.*;

class VibratoSynthesizerTest {

	/**
	 * A fake MusicSynthesizer for testing purposes.
	 */
    static class FakeSynth implements MusicSynthesizer {
        private final double[] samples;
        boolean called = false;

        FakeSynth(double[] samples) {
            this.samples = samples;
        }

        @Override
        public void synthesize() {
            called = true;
        }

        @Override
        public double[] getSamples() {
            return samples;
        }
    }

	/**
	 * Test that VibratoSynthesizer correctly delegates synthesis to the base
	 * synthesizer.
	 */
    @Test
    void testSynthesizeDelegatesToBaseSynth() {
        FakeSynth base = new FakeSynth(new double[]{1.0, 2.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 5.0, 44100.0);

        vib.synthesize();

        assertTrue(base.called);
    }

	/**
	 * Test that VibratoSynthesizer adds vibrato effect to the samples.
	 */
    @Test
    void testVibratoAddsSineVariation() {
        double[] baseSamples = {0.0, 0.0, 0.0};
        FakeSynth base = new FakeSynth(baseSamples);
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 1.0, 1.0, 1.0);

        double[] result = vib.getSamples();

        assertEquals(0.0, result[0], 1e-9); // sin(0)
        assertEquals(Math.sin(2 * Math.PI * 1 * (1 / 1.0)), result[1], 1e-9);
        assertEquals(Math.sin(2 * Math.PI * 1 * (2 / 1.0)), result[2], 1e-9);
    }
    /**
     * Test that VibratoSynthesizer respects depth and speed parameters.
     */
    @Test
    void testDepthAndSpeedAffectResult() {
        FakeSynth base = new FakeSynth(new double[]{1.0, 1.0, 1.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 2.0, 10.0);

        double[] result = vib.getSamples();

        assertTrue(result[0] >= 0.5 && result[0] <= 1.5);
        assertTrue(result[1] >= 0.5 && result[1] <= 1.5);
    }
}
