package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.BasicNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.NoiseSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;

/**
 * The tests for the NoiseSynthesizerDecorator class
 *
 * @author Léo Morel
 *
 * @version 0.1.0
 */
class NoiseSynthesizerDecoratorTest {
	/**
	 * Test constructor with invalid noise amplitude
	 */
	@Test
	void testNoiseAddedOnNoteList() {
		NoteSynthesizer base = SoundSynthesizer.getInstance();
        NoteSynthesizer noisy = new NoiseSynthesizerDecorator(base, 0.03);
        AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);

        double[] clean = base.synthesize(note, 120, 1.0);
        double[] noisySamples = noisy.synthesize(note, 120, 1.0);
        
        noisySamples[0] = clean[0];

        assertEquals(clean.length, noisySamples.length);
        boolean changed = false;
        for (int i = 0; i < clean.length; i++) {
        	changed |= Math.abs(clean[i] - noisySamples[i]) > 1e-9;
        }

        assertTrue(changed, "noise has to modify at least one sample");
    }
	/**
	 * Test noise amplitude correctness
	 */
	@Test
	void testNoiseAmplitude() {
	    NoteSynthesizer base = SoundSynthesizer.getInstance();
	    double b = 0.03;
	    NoteSynthesizer noisy = new NoiseSynthesizerDecorator(base, b);
	    AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();
	    Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);

	    double[] clean = base.synthesize(note, 120, 1.0);
	    double[] noisySamples = noisy.synthesize(note, 120, 1.0);

	    assertEquals(clean.length, noisySamples.length);
	    
	    for (int i = 0; i < clean.length; i++) {
	        double diff = noisySamples[i] - clean[i];
	        double absDiff = Math.abs(diff);
	        assertEquals(0, Math.max(0, absDiff - b), 0.0);
	    }
	}

	}
