package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
/**
 * Tests for the Instrument enum
 *
 * @author Léo Morel
 *
 * @version 1.0.0
 */
public class InstrumentTest {

    private static final int SAMPLE_RATE = 44100;
    
    /**
	 * Test to ensure that getSynthesizer() does not return null for any instrument.
	 */
    @Test
    void testGetSynthesizerNotNull() {
        for (Instrument instrument : Instrument.values()) {
            assertNotNull(instrument.getSynthesizer(),
                    "Le synthétiseur de " + instrument.name() + " ne devrait pas être null");
        }
    }
    
    /**
	 * Test to ensure that getSynthesizer() returns an instance of NoteSynthesizer
	 * for all instruments.
	 * */
    @Test
    void testGetSynthesizerType() {
        for (Instrument instrument : Instrument.values()) {
            assertTrue(instrument.getSynthesizer() instanceof NoteSynthesizer,
                    instrument.name() + " doit renvoyer un NoteSynthesizer");
        }
    }
    
    /**
	 * Test to ensure that getSynthesizer() returns the same instance on multiple calls.
	 * */
    @Test
    void testGetSynthesizerReturnsSameInstance() {
        for (Instrument instrument : Instrument.values()) {
            NoteSynthesizer s1 = instrument.getSynthesizer();
            NoteSynthesizer s2 = instrument.getSynthesizer();
            assertSame(s1, s2,
                    "Le synthétiseur de " + instrument.name() + " devrait être le même à chaque appel");
        }
    }
}
