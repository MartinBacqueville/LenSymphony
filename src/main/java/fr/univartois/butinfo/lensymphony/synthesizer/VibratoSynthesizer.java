package fr.univartois.butinfo.lensymphony.synthesizer;

public class VibratoSynthesizer implements MusicSynthesizer {

	/**
	 * The base synthesizer to which vibrato effect will be applied.
	 */
    private final MusicSynthesizer baseSynth;
	
    /**
	 * The depth of the vibrato effect.
	 */
    private final double depth; 
    
    /**
     * The speed of the vibrato effect.
     */
    private final double speed; 
	
    /**
	 * The sample rate of the audio.
	 */
    private final double sampleRate; 

    public VibratoSynthesizer(MusicSynthesizer baseSynth, double depth, double speed, double sampleRate) {
        this.baseSynth = baseSynth;
        this.depth = depth;
        this.speed = speed;
        this.sampleRate = sampleRate;
    }

    /**
     * Synthesize the audio samples with vibrato effect.
     */
    @Override
    public void synthesize() {
        baseSynth.synthesize();
    }
    
	/**
	 * Get the synthesized audio samples with vibrato effect.
	 *
	 * @return The audio samples as a double array.
	 */
    @Override
    public double[] getSamples() {
        double[] samples = baseSynth.getSamples();
        double[] result = new double[samples.length];

        for (int i = 0; i < samples.length; i++) {
            double t = i / sampleRate;
            double vibrato = depth * Math.sin(2 * Math.PI * speed * t);
            result[i] = samples[i] + vibrato;
        }

        return result;
    }
}
