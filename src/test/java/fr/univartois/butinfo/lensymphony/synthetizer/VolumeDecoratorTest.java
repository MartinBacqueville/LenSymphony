package fr.univartois.butinfo.lensymphony.synthetizer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VolumeDecorator;

/**
 * Unit test for {@link VolumeDecorator}.
 *
 * @author
 *   baptiste.dewaele
 * @version
 *   0.1.0
 */
class VolumeDecoratorTest {

    /**
     * Tests that the {@link VolumeDecorator} correctly multiplies
     * the amplitude of the synthesized sound.
     */
    @Test
    void testVolumeMultiplier() {
        // Fake synthesizer returning fixed values
        NoteSynthesizer baseSynth = (note, tempo, volume) -> new double[] {1.0, -0.5, 0.25};

        // Decorate it with a volume multiplier of 0.5
        VolumeDecorator volumeDecorator = new VolumeDecorator(baseSynth, 0.5);

        // Call synthesize (Note can be null since our fake synth ignores it)
        double[] result = volumeDecorator.synthesize((Note) null, 120, 1.0);

        // Check that all values are multiplied by 0.5
        assertEquals(0.5, result[0], 1e-9);
        assertEquals(-0.25, result[1], 1e-9);
        assertEquals(0.125, result[2], 1e-9);
    }
}
