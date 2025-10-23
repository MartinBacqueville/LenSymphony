package fr.univartois.butinfo.lensymphony.synthetizer;

/**
 * This file is part of the lensymphony project.
 *
 * (c) 2025 Baptiste Dewaele
 * All rights reserved.
 */

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.MusicNote;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangleSynthesizer;

/**
 * Unit tests for the {@link TriangleSynthesizer} class.
 * <p>
 * This test checks that the synthesizer:
 * <ul>
 *   <li>Generates the correct number of samples based on note duration.</li>
 *   <li>Produces a non-silent signal.</li>
 * </ul>
 *
 * @author
 *   Baptiste Dewaele
 * @version
 *   0.1.0
 */
class TriangleSynthesizerTest {

    /**
     * The sample rate used for audio synthesis (in Hz).
     */
    private static final int SAMPLE_RATE = 44100;

    /**
     * Tests the {@link TriangleSynthesizer#synthesize(MusicNote, int, double)} method.
     * Ensures the generated sample length matches the expected duration
     * and that the output is not completely silent.
     */
    @Test
    void testSynthesizeFunction() {
        MusicNote note = new MusicNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        NoteSynthesizer synthesizer = TriangleSynthesizer.getInstance();
        int tempo = 120;
        double volume = 0.5;

        int expectedSize = (note.getDuration(tempo) * SAMPLE_RATE) / 1000;
        double[] samples = synthesizer.synthesize(note, tempo, volume);

        assertEquals(expectedSize, samples.length, "Sample array length must match note duration.");
        assertNotEquals(0.0, samples[10], "The signal should not be silent.");
    }
}
