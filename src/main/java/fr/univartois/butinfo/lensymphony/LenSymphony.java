/**
 * LenSymphony - A simple music synthesizer library developed in Lens, France.
 * Copyright (c) 2025 Romain Wallon - Université d'Artois.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE
 * USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import fr.univartois.butinfo.lensymphony.musicxml.MusicXMLSaxParser;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.BasicNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Instrument;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.Piece;
import fr.univartois.butinfo.lensymphony.notes.Staff;
import fr.univartois.butinfo.lensymphony.synthesizer.MultiVoiceSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SimpleMusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;

/**
 * The LenSymphony class provides a simple application to synthesize and play music from a
 * MusicXML file.
 * This file must be provided as a command line argument to the application.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class LenSymphony {

    /**
     * The note factory used to create notes.
     * TODO: You have to set it with your own implementation.
     */
	private static AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();

    /**
     * The note synthesizer used to synthesize notes.
     * TODO: You have to set it with your own implementation.
     */
    private static NoteSynthesizer noteSynthesizer = SoundSynthesizer.getInstance();

    /**
     * Disables instantiation.
     */
    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * The main method of the application.
     *
     * @param args The command line arguments, which must contain exactly the path to the
     *        MusicXML file to play.
     *
     * @throws Exception If any error occurs.
     */
    public static void main(String[] args) throws Exception {
        File musicFile = new File("src/main/java/fr/univartois/butinfo/lensymphony/mystere-3.xml"); 

        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();

        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(musicFile, handler);

        Map<String, List<Note>> parts = handler.getParts();

        List<MusicSynthesizer> synthList = new ArrayList<>();

        for (Map.Entry<String, List<Note>> entry : parts.entrySet()) {
            String partId = entry.getKey();
            List<Note> notes = entry.getValue();

            Instrument instrument;
            switch (partId) {
                case "P1": 
                    instrument = Instrument.PIANO; 
                    break;
                case "P2": 
                    instrument = Instrument.GUITAR; 
                    break;
                case "P3": 
                    instrument = Instrument.FLUTE_ALIEN; 
                    break;
                case "P4": 
                    instrument = Instrument.XYLONPHONE; 
                    break;
                case "P5": 
                    instrument = Instrument.HARP; 
                    break;
                case "P6": 
                    instrument = Instrument.FLUTE; 
                    break;
                case "P7": 
                    instrument = Instrument.VIOLIN; 
                    break;
                case "P8": 
                    instrument = Instrument.PIANO; 
                    break;
                default: 
                    instrument = Instrument.XYLONPHONE; 
                    break;
            }

            Staff staff = new Staff(notes, instrument);

            Piece piece = new Piece(handler.getTempo());
            piece.addStaff(staff);

            MusicSynthesizer synth = new SimpleMusicSynthesizer(
                piece.getTempo(), staff, noteSynthesizer, piece
            );

            synthList.add(synth);
            System.out.println("Partie " + partId + " jouée par " + instrument);
        }

        MultiVoiceSynthesizer multiSynth = new MultiVoiceSynthesizer(synthList);

        multiSynth.synthesize();
        multiSynth.play();
    }




}
