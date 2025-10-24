/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 marve
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizerDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;

/**
 * Le type HarmonicSynthesizerTest
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
class HarmonicSynthesizerTest {
private static final int SAMPLE_RATE = 44100;

	/**
	 * Tests the synthesize function of the HarmonicSynthesizerDecorator
	 */
    @Test
    void testSynthesizeFunction() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
        NoteSynthesizer synthesizer = new HarmonicsSynthesizerDecorator(SoundSynthesizer.getInstance(), 5, (i) -> i, (i,t) -> Math.sqrt(i));
        int tempo = 120;
        double volume = 0.5;

        int size = (note.getDuration(tempo) * SAMPLE_RATE) / 1000;
        double[] synthetizedSound = synthesizer.synthesize(note, tempo, volume);

        assertEquals(size, synthetizedSound.length, "array size must be the right one");


        assertNotEquals(0.0, synthetizedSound[10], "sound shouldn't be null");
    }
}

