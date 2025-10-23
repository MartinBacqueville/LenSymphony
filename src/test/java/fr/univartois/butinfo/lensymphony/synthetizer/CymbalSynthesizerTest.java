package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.CymbalSynthesizer;
/**
 * The tests for the CymbalSynthesizer class
 *
 * @author Léo Morel
 *
 * @version 0.1.0
 */
class CymbalSynthesizerTest {

    private static final int SAMPLE_RATE = 44100;
    
    /**
     * Tests that the synthesized sound array has the correct length
     * and contains non-zero values for a typical note.
     */

    @Test
    void testSynthesizeFunction() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
        int tempo = 120;
        double volume = 0.5;

        int size = (note.getDuration(tempo) * SAMPLE_RATE) / 1000;

        CymbalSynthesizer synth =  (CymbalSynthesizer) CymbalSynthesizer.getInstance();
        double[] synthetisedSound = synth.synthesize(note, tempo, volume);

        assertEquals(size, synthetisedSound.length, "array size must be correct");
        assertNotEquals(0.0, synthetisedSound[10], "sound shouldn't be null");
    }
    
    /**
     * Tests that the synthesized sound array has the expected length
     * when the note has a very low pitch.
     */
    @Test
    void testZeroFrequency() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 0), NoteValue.QUARTER);
        int tempo = 120;
        double volume = 0.5;

        CymbalSynthesizer synth = (CymbalSynthesizer) CymbalSynthesizer.getInstance();
        double[] synthetisedSound = synth.synthesize(note, tempo, volume);
        assertEquals(22050, synthetisedSound.length, "sound array must be empty for frequency 0");
    }
}
