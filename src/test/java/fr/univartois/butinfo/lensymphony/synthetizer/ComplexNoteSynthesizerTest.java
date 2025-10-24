package fr.univartois.butinfo.lensymphony.synthetizer;

import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexNoteSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for ComplexNoteSynthesizerDecorator
 * @author Léo MOrel
 * @version 1.0
 */
class ComplexNoteSynthesizerDecoratorTest {
	/** A dummy NoteSynthesizer for testing purposes */
	private static class DummySynthesizer implements NoteSynthesizer {
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            int size = (note.getDuration(tempo) * NoteSynthesizer.SAMPLE_RATE) / 1000;
            double[] samples = new double[size];
            for (int i = 0; i < size; i++) {
                double t = i / (double) NoteSynthesizer.SAMPLE_RATE;
                samples[i] = Math.sin(2 * Math.PI * note.getFrequency() * t) * volume;
            }
            return samples;
        }
    }
	
	/*  * Tests that the synthesized samples are not null and have expected properties*/
    @Test
    void testSynthesize() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);

        int tempo = 120;
        double volume = 1.0;
        int harmonics = 5;

        NoteSynthesizer dummySynth = new DummySynthesizer();
        ComplexNoteSynthesizerDecorator complexSynth = new ComplexNoteSynthesizerDecorator(dummySynth, harmonics);
        double[] samples = complexSynth.synthesize(note, tempo, volume);
        assertNotNull(samples, "Synthesized array should not be null");
        assertTrue(samples.length > 0, "Synthesized array should have positive length");

        boolean hasNonZero = false;
        for (double s : samples) {
            assertTrue(Double.isFinite(s), "Sample values should be finite");
            if (Math.abs(s) > 1e-6) {
                hasNonZero = true;
            }
        }
        assertTrue(hasNonZero, "Synthesized sound should not be all zeros");
    }
}
