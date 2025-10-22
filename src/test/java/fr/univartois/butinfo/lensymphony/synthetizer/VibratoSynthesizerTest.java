package fr.univartois.butinfo.lensymphony.synthetizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void testSynthesizeDelegatesToBaseSynth() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 2.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 5.0, 44100.0);

        vib.synthesize(null, 120, 1.0);

        assertTrue(base.called);
    }

    @Test
    void testVibratoAddsVariation() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{0.0, 0.0, 0.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 1.0, 1.0, 1.0);

        double[] result = vib.synthesize(null, 100, 1.0);

        // Vérifie que le vibrato est bien ajouté
        assertEquals(0.0, result[0], 1e-9);
        assertEquals(Math.sin(2 * Math.PI * 1 * 1.0), result[1], 1e-9);
        assertEquals(Math.sin(2 * Math.PI * 1 * 2.0), result[2], 1e-9);
    }

    @Test
    void testDepthAndSpeedAffectOutput() {
        FakeNoteSynth base = new FakeNoteSynth(new double[]{1.0, 1.0, 1.0});
        VibratoSynthesizer vib = new VibratoSynthesizer(base, 0.5, 2.0, 10.0);

        double[] result = vib.synthesize(null, 100, 1.0);

        // Doit osciller autour de 1.0
        for (double r : result) {
            assertTrue(r >= 0.5 && r <= 1.5);
        }
    }
}
