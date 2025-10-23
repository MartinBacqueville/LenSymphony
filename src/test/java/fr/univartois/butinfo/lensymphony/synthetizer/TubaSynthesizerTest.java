package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.TubaSynthesizer;

class TubaSynthesizerTest {

    private static final int SAMPLE_RATE = 44100;

    @Test
    void testSynthesizeFunction() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 2), NoteValue.HALF);
        int tempo = 120;
        double volume = 0.7;

        int size = (note.getDuration(tempo) * SAMPLE_RATE) / 1000;

        TubaSynthesizer synth = (TubaSynthesizer) TubaSynthesizer.getInstance();
        double[] synthetisedSound = synth.synthesize(note, tempo, volume);

        assertEquals(size, synthetisedSound.length, "array size must be correct");
        assertNotEquals(0.0, synthetisedSound[10], "sound shouldn't be null");
    }

    @Test
    void testZeroFrequency() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 0), NoteValue.QUARTER);
        int tempo = 120;
        double volume = 0.5;

        TubaSynthesizer synth = (TubaSynthesizer) TubaSynthesizer.getInstance();
        double[] synthetisedSound = synth.synthesize(note, tempo, volume);

        assertEquals(22050, synthetisedSound.length);
    }
}
