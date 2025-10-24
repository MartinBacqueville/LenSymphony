package fr.univartois.butinfo.lensymphony.synthetizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoAlienSynthesizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the VibratoAlienSynthesizer class
 *
 * @author Léo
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

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return (int) (duration * 1000);
        }
    }

    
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

    private Note makeFakeNote() {
        return new FakeNote(440.0, 1.0); 
    }

    @Test
    void testDelegation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 2.0});
        VibratoAlienSynthesizer alien = new VibratoAlienSynthesizer(base, 0.5, 5.0);

        alien.synthesize(makeFakeNote(), 120, 1.0);

        assertTrue(base.called);
    }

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

    @Test
    void testDepthInfluencesAmplitude() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.2, 0.2, 0.2, 0.2});
        VibratoAlienSynthesizer lowDepth = new VibratoAlienSynthesizer(base, 0.1, 3.0);
        VibratoAlienSynthesizer highDepth = new VibratoAlienSynthesizer(base, 1.0, 3.0);

        double[] low = lowDepth.synthesize(makeFakeNote(), 100, 1.0);
        double[] high = highDepth.synthesize(makeFakeNote(), 100, 1.0);

        double maxLow = 0, maxHigh = 0;
        for (int i = 0; i < low.length; i++) {
            maxLow = Math.max(maxLow, Math.abs(low[i]));
            maxHigh = Math.max(maxHigh, Math.abs(high[i]));
        }
        double diff = maxHigh - maxLow;
        assertTrue(diff > 1e-3 );
    }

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
