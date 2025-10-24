package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.BassDrumSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
/**
 * Tests for the BassDrumSynthesizer class
 *
 * @author Martin Bacqueville
 *
 * @version 1.0.0
 */
public class BassDrumSynthesizerTest {

    /**
     * A simple Note implementation for testing
     */
    private static class TestNote implements Note {
        private final int duration;
        private final double frequency;

        TestNote(int duration, double frequency) {
            this.duration = duration;
            this.frequency = frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return duration;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public String toString() {
            return "TestNote[" + frequency + "Hz, " + duration + "ms]";
        }
    }
    /**
	 * Tests that the synthesized samples are not null and have expected properties
	 */
    @Test
    void testSynthesizeReturnsNonNullArray() {
        Note note = new TestNote(1000, 60.0); 
        BassDrumSynthesizer synth = (BassDrumSynthesizer) BassDrumSynthesizer.getInstance();
        double[] samples = synth.synthesize(note, 120, 1.0);

        assertNotNull(samples, "Le tableau de samples ne doit pas être nul");
        assertTrue(samples.length > 0, "Le tableau doit contenir des échantillons");
    }
    /*
     * Tests that the synthesized samples decay over time
     */
    @Test
    void testSamplesDecayOverTime() {
        Note note = new TestNote(1000, 60.0);
        BassDrumSynthesizer synth = (BassDrumSynthesizer) BassDrumSynthesizer.getInstance();
        double[] samples = synth.synthesize(note, 120, 1.0);

        int len = samples.length;
        int quarter = len / 4;
        double avgStart = 0, avgEnd = 0;

        for (int i = 0; i < quarter; i++) avgStart += Math.abs(samples[i]);
        for (int i = len - quarter; i < len; i++) avgEnd += Math.abs(samples[i]);

        avgStart /= quarter;
        avgEnd /= quarter;

        assertTrue(avgEnd < avgStart, "L’amplitude doit décroître avec le temps (enveloppe exponentielle)");
    }
    /**
     * Tests that BassDrumSynthesizer is a singleton
     */
    @Test
    void testSingletonInstance() {
        NoteSynthesizer s1 = BassDrumSynthesizer.getInstance();
        NoteSynthesizer s2 = BassDrumSynthesizer.getInstance();
        assertSame(s1, s2, "BassDrumSynthesizer doit être un singleton");
    }
    /**
	 * Tests that the synthesized samples stay within a reasonable range
	 */
    @Test
    void testOutputWithinValidRange() {
        Note note = new TestNote(1000, 60.0);
        BassDrumSynthesizer synth = (BassDrumSynthesizer) BassDrumSynthesizer.getInstance();
        double[] samples = synth.synthesize(note, 120, 1.0);

        for (double s : samples) {
            assertTrue(s <= 2.0 && s >= -2.0,
                    "Les échantillons doivent rester dans une plage raisonnable (pas de saturation)");
        }
    }
}
