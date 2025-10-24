package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import java.util.Random;

/**
 * Synthétiseur alien extrême : gros WOAOOW, chaos et modulation fluide.
 */
public class VibratoAlienSynthesizer extends NoteSynthesizerDecorator {

    private final double depth; // intensité de la modulation de pitch
    private final double speed; // vitesse moyenne du vibrato
    private final Random random = new Random();

    public VibratoAlienSynthesizer(NoteSynthesizer decoratedSynthesizer, double depth, double speed) {
        super(decoratedSynthesizer);
        this.depth = depth;
        this.speed = speed;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double baseFreq = note.getFrequency();
        double[] base = decoratedSynthesizer.synthesize(note, tempo, volume);
        double[] result = new double[base.length];

        double phase = 0.0;
        double chaosPhase = random.nextDouble() * Math.PI * 2;

        for (int i = 0; i < base.length; i++) {
            double t = i / (double) SAMPLE_RATE;

            // 🌊 Chaos borné, fluide et organique
            double chaotic = Math.tanh(
                    1.2 * Math.sin(2 * Math.PI * 0.25 * t + chaosPhase)
                  + 0.8 * Math.sin(2 * Math.PI * 1.3 * t + chaosPhase * 0.5)
                  + 0.6 * (random.nextDouble() - 0.5)
            );

            // 🎚️ Fréquence qui "respire" : lente, profonde, mais centrée
            double modFreq = baseFreq * (1 + depth * chaotic * Math.sin(2 * Math.PI * (speed * 0.6) * t));

            // ⚡ Phase mise à jour selon la fréquence instantanée
            phase += 2 * Math.PI * modFreq / SAMPLE_RATE;
            if (phase > 2 * Math.PI) phase -= 2 * Math.PI;

            // 💨 Amplitude pulsante : effet de “respiration” sonore
            double ampMod = 0.9
                    + 0.4 * Math.sin(2 * Math.PI * (speed * 0.3) * t + chaosPhase)
                    + 0.25 * Math.sin(2 * Math.PI * (speed * 0.6) * t)
                    + 0.1 * chaotic;

            // 💥 Ajout d’impulsions “alien pop” très rares (perceptibles mais maîtrisées)
            if (random.nextDouble() < 0.0008) {
                ampMod += 0.8; // mini explosion sonore
            }

            // 🌀 Combinaison finale : base + woaoow alien + chaos
            result[i] = Math.sin(phase) * base[i] * ampMod;
        }

        return result;
    }
}
