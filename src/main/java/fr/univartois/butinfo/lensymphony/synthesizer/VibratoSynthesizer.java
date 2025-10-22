package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Applique un effet de vibrato à un synthétiseur de notes.
 *
 * Le vibrato est une modulation périodique de la hauteur (fréquence),
 * ici simulée en ajoutant une variation sinusoïdale à chaque échantillon.
 */
public class VibratoSynthesizer extends NoteSynthesizerDecorator {

    /**
     * Profondeur du vibrato (amplitude de la variation).
     */
    private final double depth;

    /**
     * Vitesse du vibrato en Hertz.
     */
    private final double speed;

    /**
     * Fréquence d’échantillonnage (en Hz).
     */
    private final double sampleRate;

    /**
     * Construit un synthétiseur décoré ajoutant un effet de vibrato.
     *
     * @param decoratedSynthesizer Le synthétiseur de base à décorer.
     * @param depth Profondeur du vibrato.
     * @param speed Vitesse du vibrato (Hz).
     * @param sampleRate Fréquence d’échantillonnage.
     */
    public VibratoSynthesizer(NoteSynthesizer decoratedSynthesizer,double depth, double speed, double sampleRate) {
        super(decoratedSynthesizer);
        this.depth = depth;
        this.speed = speed;
        this.sampleRate = sampleRate;
    }
    
	/**
	 * Synthétise une note avec un effet de vibrato.
	 *
	 * @param note   La note à synthétiser.
	 * @param tempo  Le tempo en BPM.
	 * @param volume Le volume de la note (0.0 à 1.0).
	 * @return Un tableau d’échantillons audio représentant la note synthétisée avec
	 *         vibrato.
	 */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] samples = decoratedSynthesizer.synthesize(note, tempo, volume);
        double[] result = new double[samples.length];

        for (int i = 0; i < samples.length; i++) {
            double t = i / sampleRate;
            double vibrato = depth * Math.sin(2 * Math.PI * speed * t);
            result[i] = samples[i] + vibrato;
        }

        return result;
    }
}
