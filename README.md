# LenSymphony - A simple music synthesizer library developed in Lens

This project provides a *Java* library for representing and synthesizing
musical pieces.
It allows users to define musical notes, silences, and staffs, and to
synthesize the sound of a complete musical piece using virtual instruments.

## Overview

This library is composed of the following classes:

```plantuml
skinparam classAttributeIconSize 0

' ===== ENUMS =====
enum NoteValue {
    WHOLE
    HALF
    QUARTER
    EIGHTH
    SIXTEENTH
    THIRTY_SECOND
    SIXTY_FOURTH
    ONE_HUNDRED_TWENTY_EIGHTH
    TWO_HUNDRED_FIFTY_SIXTH
    +fractionOfWhole(): double
    +duration(tempo: int): int
    +fromString(type: String): NoteValue
}

enum PitchClass {
    C
    C_SHARP_D_FLAT
    D
    D_SHARP_E_FLAT
    E
    F
    F_SHARP_G_FLAT
    G
    G_SHARP_A_FLAT
    A
    A_SHARP_B_FLAT
    B
    +fromName(name: String): PitchClass
}

enum Instrument {
    SYNTHETIC
    COMPLEX
    -synth : NoteSynthesizer
    +Instrument()
    +getSynthesizer() : NoteSynthesizer
}
class NoteSynthesizerDecorator implements NoteSynthesizer {
    #decoratedSynthesizer : NoteSynthesizer
    +NoteSynthesizerDecorator()
}

class ComplexNoteSynthesizerDecorator extends NoteSynthesizerDecorator {
    #harmonics : int
    +ComplexNoteSynthesizerDecorator()
    +synthesize() : double[]
}

' ===== CORE CLASSES =====
class NotePitch {
    -pitchClass: PitchClass
    -octave: int
    -frequency: double
    +flat(): NotePitch
    +sharp(): NotePitch
    +frequency(): double
}

interface Note {
    +getFrequency(): double
    +getDuration(tempo: int): int
}

interface AbstractNoteFactory {
    +createRest(value: NoteValue): Note
    +createNote(pitch: NotePitch, value: NoteValue): Note
    +createDottedNote(note: Note): Note
    +createTiedNotes(notes: List<Note>): Note
}

' ===== PARSING =====
class MusicXMLSaxParser {
    -noteFactory: AbstractNoteFactory
    +getTempo(): int
    +getParts(): Map<String, List<Note>>
    +getNotes(partId: String): List<Note>
}

' ===== SYNTH =====
interface NoteSynthesizer {
    +synthesize(note: Note, tempo: int, volume: double): double[]
}

interface MusicSynthesizer {
    +synthesize(): void
    +getSamples(): double[]
    +getAudioData(): byte[]
    +play(): void
    +save(filename: String): void
}

class SimpleMusicSynthesizer {
    -DEFAULT_VOLUME: double
    -notes: Iterable<Note>
    -synthesizer: NoteSynthesizer
    -tempo: int
    -samples: double[]
    -Piece piece;
    +synthesize(): void
    +getSamples(): double[]
}

class FermataOn {
    -decoratedNote: Note
    -{static} FERMATA: double = 2.0
    +FermataOn(note: Note)
    +getFrequency(): double
    +getDuration(tempo: int): int
}

class SoundSynthesizer {
    -synthesize(Note note, int tempo, double volume): double
}

class Rest {
    - value:NoteValue
    -Rest(NoteValue value)
}

class DottedNote implements Note {
    - final Note decoratedNote
    + DottedNote(Note note)
    + double getFrequency()
    + int getDuration(int tempo)
    }

class MusicNote {
    - pitch : NotePitch 
    - value : NoteValue 
    -MusicNote(NotePitch pitch, NoteValue value)
}

class Staff {
    - notes : List<Notes>
    - instrument : Instrument
    + iterator() : Iterator<Note>
    + getInstrument() : Instrument
}

class Piece{
    -tempo : int
    -staff : List<Staff>
    +Piece(int tempo)
    +getTempo : int 
    +addStaff(Staff staff)
    +iterator() : Iterator<Staff>
}

class BasicNoteFactory {
    -createRest(NoteValue value) : note
} 

class TiedNote {
    -tied: List<Note>
    -TiedNote(List<Note> notes)
    +addNote(Note note): void 
    +getDuration(int tempo): int
}

class Example {
    -noteFactory: AbstractNoteFactory
    -noteSynthesizer: NoteSynthesizer
    +main(args: String[]): void
}

class LenSymphony {
    -noteFactory: AbstractNoteFactory
    -noteSynthesizer: NoteSynthesizer
    +main(args: String[]): void
}

class MultiVoiceSynthesizer {
    -synthesizers: List<MusicSynthesizer>
    +MultiVoiceSynthesizer(synthesizers: List<MusicSynthesizer>)
    +synthesize(): void
    +getSamples(): double[]
}
class NoiseSynthesizerDecorator extends NoteSynthesizerDecorator{
    -noiseLevel : double
    -random : Random
    +NoiseSynthesizerDecorator()
    +synthesize() : double[]
}

class HarmonicsSynthesizerDecorator{
    +HarmonicsSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer, int harmonics, IntUnaryOperator h, BiFunction<Integer, Double, Double> a)
    -harmonics : int
    -h : IntUnaryOperator
    -a : BiFunction<Integer, Double, Double>
}

class VibratorSynthesizer {
    -depth : double
    -speed : Random
    +VibratorSynthesizer()
    +synthesize(Note note, int tempo, double volume) : double[]
}

class VibratoAlienSynthesizer {
    -depth : double
    -speed : Random
    +VibratoAlienSynthesizer()
    +synthesize(Note note, int tempo, double volume) : double[]
}

class BassDrumSynthesizer {
    -F_START : double
    -F_END : double
    -DECAY : double
    -INSTANCE : NoteSynthesizer
    +getInstance() : NoteSynthesizer
    +synthesize(Note note, int tempo, double volume) : double[]
}

class TubaSynthesizer {
    -ATTACK : double
    -DECAY : double
    -VIBRATORATE : double
    -VIBRATODEPTH : NoteSynthesizer
    -INSTANCE : NoteSynthesizer
    -TubaSynthesizer()
    +getInstance() : NoteSynthesizer
    +synthesize(Note note, int tempo, double volume) : double[]
}

class TromboneSynthesizer {
    -ATTACK : double
    -DECAY : double
    -VIBRATORATE : double
    -VIBRATODEPTH : NoteSynthesizer
    -INSTANCE : NoteSynthesizer
    -TromboneSynthesizer()
    +getInstance() : NoteSynthesizer
    +synthesize(Note note, int tempo, double volume) : double[]
}

class CymbalSynthesizer {
    -ATTACK : double
    -DECAY : double
    -INSTANCE : NoteSynthesizer
    -random : random
    -CymbalSynthesizer()
    +getInstance() : NoteSynthesizer
    +synthesize(Note note, int tempo, double volume) : double[]
}

class TriangleSynthesizer {
        - static final NoteSynthesizer INSTANCE
        - TriangleSynthesizer()
        + static NoteSynthesizer getInstance()
        + double[] synthesize(Note note, int tempo, double volume)
}

class VolumeDecorator {
    -volumeMultiplier : double
    +VolumeDecorator(NoteSynthesizer decoratedSynthesizer, double volumeMultiplier)
    +synthesize(Note note, int tempo, double volume) : double[]
}

TriangleSynthesizer --> Note : uses
MusicSynthesizer <|.. MultiVoiceSynthesizer
Note <|.. FermataOn
FermataOn o--> Note : decorates
DottedNote --> Note : «decorates»
NotePitch --> PitchClass
AbstractNoteFactory --> Note : creates
MusicXMLSaxParser ..> AbstractNoteFactory : uses
BasicNoteFactory ..> AbstractNoteFactory : uses
SimpleMusicSynthesizer --> NoteSynthesizer : uses
SoundSynthesizer --> NoteSynthesizer : uses
CymbalSynthesizer --> NoteSynthesizer : uses
TromboneSynthesizer --> NoteSynthesizer : uses
TubaSynthesizer --> NoteSynthesizer : uses
BassDrumSynthesizer --> NoteSynthesizer : uses
SimpleMusicSynthesizer --> Note : uses
VolumeDecorator --> NoiseSynthesizerDecorator : uses
VibratorSynthesizer --> NoiseSynthesizerDecorator : uses
VibratoAlienSynthesizer --> NoiseSynthesizerDecorator : uses
HarmonicsSynthesizerDecorator --> NoiseSynthesizerDecorator : uses
Rest --> Note : uses
TiedNote --> Note : uses
MusicNote --> Note : uses
SimpleMusicSynthesizer ..|> MusicSynthesizer
Example ..> MusicXMLSaxParser : uses
LenSymphony ..> MusicXMLSaxParser : uses
Staff --> Note : uses
Staff --> Instrument : uses
Piece --> Staff : uses
LenSymphony --> Piece : uses
LenSymphony --> SimpleMusicSynthesizer : uses
LenSymphony --> SoundSynthesizer : uses
```

## Feature list

| Features                                               | Design Pattern(s) (?)       | Author(s) |
|--------------------------------------------------------|-----------------------------|-----------|
| Representation of a note's pitch (name + octave)       |                             |Baptiste Dewaele           |
| Representation of a note/silence value                 |                             |Baptiste Dewaele           |
| Representation of a musical note                       |                             |Martin Bacqueville|
| Representation of a silence                            |                             |Martin Bacqueville|
| Representation of a point on a note                    |                             |Baptiste Dewaele           |
| Representation of a tie between notes                  |                             |Jean-Baptiste Hie           |
| Representation of a staff                              |                             |Martin Bacqueville           |
| Traversal of notes/silences in a staff                 |                             |Jean-Baptiste Hie           |
| Representation of a musical piece                      |                             |Léo Morel           |
| Creation of musical elements (notes, silences)         |                             |Jean-Baptiste Hie|
| Generation of the "pure" sound for a note              |                             |Léo Morel  |
| Addition of harmonics to the sound of a note           |                             |Martin Bacqueville & Léo Morel           |
| Application of an ADSR envelope to the sound of a note |                             |Baptiste Dewaele|
| Application of a vibrato to the sound of a note        |                             |Jean-Baptiste Hie|
| Addition of random noise to the sound of a note        |                             |Jean-Baptiste Hie|
| Synthesis of the bass drum sound                       |                             |Jean-Baptiste Hie|
| Synthesis of the snare drum sound                      |                             |Martin Bacqueville|
| Synthesis of the cymbal sound                          |                             |Léo Morel|
| Synthesis of the triangle sound                        |                             |Baptiste Dewaele|
| Synthesis of the Trombone sound                         |                             |Léo Morel|
| Synthesis of the Tuba sound                       |                             |Léo Morel|
| Definition of virtual instruments                      |                             |Martin Bacqueville, Léo Morel, Baptiste Dewaele, Jean-Baptiste Hie           |
| Synthesis of the ensemble piece sound                  |                             |Martin Bacqueville, Léo Morel, Baptiste Dewaele, Jean-Baptiste Hie|
| Command line management                                |                             |Martin Bacqueville|

## Team

This project has been developed by:

- Jean-Baptiste Hie
- Martin Bacqueville
- Léo Morel
- Baptiste Dewaele
