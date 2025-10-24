package fr.univartois.butinfo.lensymphony.synthetizer;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.MultiVoiceSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
/**
 * The tests for the MultiVoiceSynthesizer class
 *
 * @author Jean-Baptiste Hie
 *
 * @version 0.1.0
 */
class MultiVoiceSynthesizerTest {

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
	 * Test that synthesize calls all underlying synthesizers
	 */
    @Test
    void testSynthesizeCallsAllSynthesizers() {
        FakeSynth s1 = new FakeSynth(new double[]{1});
        FakeSynth s2 = new FakeSynth(new double[]{2});
        FakeSynth s3 = new FakeSynth(new double[]{3});

        MultiVoiceSynthesizer multi = new MultiVoiceSynthesizer(List.of(s1, s2, s3));
        multi.synthesize();

        assertTrue(s1.called);
        assertTrue(s2.called);
        assertTrue(s3.called);
    }
    /**
     * Test that getSamples correctly averages samples from all synthesizers
     */
    @Test
    void testGetSamplesSameLength() {
        FakeSynth s1 = new FakeSynth(new double[]{1.0, 2.0, 3.0});
        FakeSynth s2 = new FakeSynth(new double[]{2.0, 3.0, 4.0});

        MultiVoiceSynthesizer multi = new MultiVoiceSynthesizer(List.of(s1, s2));
        double[] result = multi.getSamples();

        assertArrayEquals(new double[]{1.5, 2.5, 3.5}, result, 1e-9);
    }
    /**
	 * Test that getSamples correctly handles synthesizers with different sample lengths
	 */
    @Test
    void testGetSamplesDifferentLengths() {
        FakeSynth s1 = new FakeSynth(new double[]{1.0, 2.0});
        FakeSynth s2 = new FakeSynth(new double[]{3.0, 4.0, 5.0});

        MultiVoiceSynthesizer multi = new MultiVoiceSynthesizer(List.of(s1, s2));
        double[] result = multi.getSamples();

        // Résultat attendu : [(1+3)/2, (2+4)/2, (0+5)/2] = [2.0, 3.0, 2.5]
        assertArrayEquals(new double[]{2.0, 3.0, 2.5}, result, 1e-9);
    }
    /**
	 * Test that getSamples works correctly with a single synthesizer
	 * */
    @Test
    void testGetSamplesSingleSynth() {
        FakeSynth s1 = new FakeSynth(new double[]{1.0, 2.0, 3.0});
        MultiVoiceSynthesizer multi = new MultiVoiceSynthesizer(List.of(s1));

        assertArrayEquals(new double[]{1.0, 2.0, 3.0}, multi.getSamples(), 1e-9);
    }
    /**
     * Test that getSamples returns an empty array when there are no synthesizers
     */
    @Test
    void testGetSamplesEmptyList() {
        MultiVoiceSynthesizer multi = new MultiVoiceSynthesizer(List.of());
        double[] result = multi.getSamples();

        assertNotNull(result);
        assertEquals(0, result.length);
    }
}