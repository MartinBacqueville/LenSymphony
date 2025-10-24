package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.List;

/**
 * The MultiVoiceSynthesizer class that mixes multiple MusicSynthesizers
 *
 * @author Jean-Baptiste Hie
 *
 * @version 0.1.0
 */
public class MultiVoiceSynthesizer implements MusicSynthesizer {

    private final List<MusicSynthesizer> synthesizers;

    public MultiVoiceSynthesizer(List<MusicSynthesizer> synthesizers) {
        this.synthesizers = synthesizers;
    }
    /**
	 * Synthesize all underlying synthesizers
	 */
    @Override
    public void synthesize() {
        for (MusicSynthesizer synth : synthesizers) {
            synth.synthesize();
        }
    }
    /**
     * Get the mixed samples from all underlying synthesizers
     */
    @Override
    public double[] getSamples() {

        int maxLength = 0;
        for (MusicSynthesizer synth : synthesizers) {
            maxLength = Math.max(maxLength, synth.getSamples().length);
        }

        double[] mixedSamples = new double[maxLength];

        for (MusicSynthesizer synth : synthesizers) {
            double[] samples = synth.getSamples();
            for (int i = 0; i < samples.length; i++) {
                mixedSamples[i] += samples[i];
            }
        }

        int nbVoices = synthesizers.size();
        for (int i = 0; i < mixedSamples.length; i++) {
            mixedSamples[i] /= nbVoices;
        }

        return mixedSamples;
    }
}
