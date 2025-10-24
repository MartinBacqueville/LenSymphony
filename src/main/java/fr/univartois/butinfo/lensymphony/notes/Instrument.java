/**
     * Ce fichier fait partie du projet lensymphony.
    *
    * (c) 2025 marve
    * Tous droits réservés.
    */

   package fr.univartois.butinfo.lensymphony.notes;

   import fr.univartois.butinfo.lensymphony.synthesizer.ADSR;
   import fr.univartois.butinfo.lensymphony.synthesizer.BassDrumSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.ComplexNoteSynthesizerDecorator;
   import fr.univartois.butinfo.lensymphony.synthesizer.CymbalSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizerDecorator;
   import fr.univartois.butinfo.lensymphony.synthesizer.NoiseSynthesizerDecorator;
   import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.SnareDrumSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.SoundSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TapDanceSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangleSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.TubaSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.VibratoAlienSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;
   import fr.univartois.butinfo.lensymphony.synthesizer.XylophoneSynthesizer;

   /**
    * The Instruments enumeration
    *
    * @author Martin Bacqueville
    *
    * @version 0.1.0
    */
   public enum Instrument {
       /**
        * An instrument that represents a synthetic sound
        */
       SYNTHETIC(SoundSynthesizer.getInstance()),
       
       COMPLEX(new ComplexNoteSynthesizerDecorator(SoundSynthesizer.getInstance(),15)),

       PIANO(new ADSR(
               new HarmonicsSynthesizerDecorator(SoundSynthesizer.getInstance(),
                       10, (j) -> j, (j,t) -> Math.exp((-2)*j*t)/j), 0.01, 0.3, 0.2, 0.5)),
       
       GUITAR(new ADSR(
               new HarmonicsSynthesizerDecorator(
                       new VibratoSynthesizer(SoundSynthesizer.getInstance(),
                               0.02, 3), 8, (j) -> j, (j,t) -> 1.5/j), 0.008, 0.05, 0.2, 2.5)),
       
       VIOLIN(new ADSR(
               new HarmonicsSynthesizerDecorator(
                       new VibratoSynthesizer(SoundSynthesizer.getInstance(),
                               0.01, 5), 8, (j) -> 3*j, (j,t) -> Math.sqrt(j)/5), 0.1, 0.2, 0.7, 0.3)),
       
       FLUTE(new ADSR(
               new HarmonicsSynthesizerDecorator(
                       new NoiseSynthesizerDecorator(
                               new VibratoSynthesizer(SoundSynthesizer.getInstance(),
                                       0.01, 5),0.003),5,(j) -> 2 * j - 1,(j, t) -> 1 / Math.pow(3, j - 1)),0.09,0.0,1.0,0.3)),
       
       FLUTE_ALIEN(new VibratoAlienSynthesizer(
                       new NoiseSynthesizerDecorator(
                               new HarmonicsSynthesizerDecorator(
                                       new ADSR(SoundSynthesizer.getInstance(),
                                               0.09, 0., 1., 0.3),5,j -> 2 * j - 1,(j, t) -> 1 / Math.pow(3, j - 1)),0.003),0.01,5)),
       
       XYLONPHONE(new ADSR(
                   new HarmonicsSynthesizerDecorator(
                           new VibratoSynthesizer(SoundSynthesizer.getInstance(),
                                   0.005,  12),10,(j) -> 2 * j,(j, t) -> Math.exp(-6 * t) / (j)),0.001,0.03,0.0,0.25)),
       
       HARP(new HarmonicsSynthesizerDecorator(
               new ADSR(SoundSynthesizer.getInstance(),
                       0.2, 0.3, 0.8, 0.7),6,i -> i,(i, t) -> Math.exp(-3 * t) / (i + 1))),

       CYMBAL(CymbalSynthesizer.getInstance()),
       TAP_DANCE(TapDanceSynthesizer.getInstance()),
       
       TRONBONNE(TubaSynthesizer.getInstance()),
       
       TUBA(TubaSynthesizer.getInstance()),
       
       TRIANGLE(TriangleSynthesizer.getInstance()),
       
       BASS_DRUM(BassDrumSynthesizer.getInstance()),
       
       SNARE_DRUM(SnareDrumSynthesizer.getInstance());

       /**
        * The synthetiser
        */
       private NoteSynthesizer synth;
       /**
        * Creates a new instance of Instrument
        * @param synth The synthetizer
        */
       Instrument(NoteSynthesizer synth) {
           this.synth = synth;
       }
       /**
        * @return The instrument's synthesizer
        */
       public NoteSynthesizer getSynthesizer() {
           return synth;
       }
   
}

