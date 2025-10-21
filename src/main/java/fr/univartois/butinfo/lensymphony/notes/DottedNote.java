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

package fr.univartois.butinfo.lensymphony.notes;

/**
 * Decorator class representing a dotted note.
 * A dotted note has a duration equal to the original note duration
 * plus half of that duration (1.5 times the original duration).
 * This class implements the Decorator pattern.
 *
 * @author Baptiste Dewaele
 *
 * @version 0.1.0
 */
public class DottedNote implements Note {

    /**
     * The note being decorated.
     */
    private final Note decoratedNote;

    /**
     * Creates a new dotted note decorating the given note.
     *
     * @param note The note to decorate with a dot.
     */
    public DottedNote(Note note) {
        this.decoratedNote = note;
    }

    /**
     * Gives the frequency of the decorated note.
     *
     * @return The frequency of the note in Hertz (Hz).
     */
    @Override
    public double getFrequency() {
        return decoratedNote.getFrequency();
    }

    /**
     * Gives the duration of the dotted note in milliseconds, given a tempo in beats per
     * minute (BPM).
     * The duration is 1.5 times the original note duration.
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The duration in milliseconds (original duration × 1.5).
     */
    @Override
    public int getDuration(int tempo) {
        return (int) (decoratedNote.getDuration(tempo) * 1.5);
    }

}
