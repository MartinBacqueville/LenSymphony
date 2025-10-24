/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 Martin Bacqueville
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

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
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Le type Command
 *
 * @author Martin Bacqueville
 *
 * @version 0.1.0
 */

@Command(name = "soundplay", mixinStandardHelpOptions = true, version = "soundplay 1.0",
description = "Plays the sound using the LenSymphony java project.")
public class MusicCommand implements Callable<Integer> {

    /**
     * L'attribut inFile...
     */
    @Option(names = {"-i", "--input"}, required = true, description = "The file to read and play/save")
    private File inFile;
    /**
     * L'attribut outFile...
     */
    @Option(names = {"-o", "--output"}, description = "The file where we will save the sound.")
    private File outFile;
    /**
     * L'attribut p...
     */
    @Option(names = {"-p", "--play"}, description = "Indicates if the file will be played") boolean p;
    /**
     * L'attribut voice...
     */
    @Option(names = {"-v", "--voice"}, description = "The voices that will be used")
    private String[] voice;
    
    /**
     * L'attribut noteFactory...
     */
    AbstractNoteFactory noteFactory = BasicNoteFactory.getInstance();
    /**
     * L'attribut noteSynthesizer...
     */
    NoteSynthesizer noteSynthesizer = SoundSynthesizer.getInstance();
    /*
     * (non-Javadoc)
     *
     * @see java.util.concurrent.Callable#call()
     */
    @Override
    public Integer call() throws Exception {

        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();

        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(inFile, handler);

        Map<String, List<Note>> parts = handler.getParts();

        List<MusicSynthesizer> synthList = new ArrayList<>();
        

        for (Map.Entry<String, List<Note>> entry : parts.entrySet()) {
            String partId = entry.getKey();
            List<Note> notes = entry.getValue();
            String result = null;
            for (String v : voice) {
                 String[] vPart = v.split(":");
                 if (vPart[0].equals(partId)) {
                     result = vPart[1];
                 }
                 
            }
            if(result != null) {

                result = result.toUpperCase();
                Piece piece;
                Staff staff;
                if (Instrument.valueOf(result) != null) {
                    staff = new Staff(notes, Instrument.valueOf(result));
                    piece = new Piece(handler.getTempo());
                    piece.addStaff(staff);
                    MusicSynthesizer synth = new SimpleMusicSynthesizer(
                        piece.getTempo(), staff, noteSynthesizer, piece
                    );
                    synthList.add(synth);
                } else {
                    staff = new Staff(notes, Instrument.PIANO);
                    piece = new Piece(handler.getTempo());
                    piece.addStaff(staff);
                }
            }
        }

        MultiVoiceSynthesizer multiSynth = new MultiVoiceSynthesizer(synthList);

        multiSynth.synthesize();
        if (p) {
            multiSynth.play();
        }
        if (outFile != null) {
            multiSynth.save(outFile.getName());
        }
        return 0;
    }
    /**
     * @param args the arguments
     */
    public void run(String[] args) {
        int exitCode = new CommandLine(new MusicCommand()).execute(args);
        System.exit(exitCode);
    }
}

