package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.List;

public class MultiVoiceSynthesizer implements MusicSynthesizer {

    private final List<MusicSynthesizer> synthesizers;

    public MultiVoiceSynthesizer(List<MusicSynthesizer> synthesizers) {
        this.synthesizers = synthesizers;
    }

    @Override
    public void synthesize() {
        for (MusicSynthesizer synth : synthesizers) {
            synth.synthesize();
        }
    }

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
