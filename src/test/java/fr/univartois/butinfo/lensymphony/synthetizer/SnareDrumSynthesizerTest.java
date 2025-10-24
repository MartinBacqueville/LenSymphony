package fr.univartois.butinfo.lensymphony.synthetizer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.SnareDrumSynthesizer;
/**
 * The tests for the SoundSynthesizer class
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */
class SnareDrumSynthesizerTest {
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
        double [] synthetisedSound = SnareDrumSynthesizer.getInstance().synthesize(note, tempo, volume);

        assertEquals(size, synthetisedSound.length, "array size must be the right one");


        assertNotEquals(0.0, synthetisedSound[10], "sound shouldn't be null");
    }
}
