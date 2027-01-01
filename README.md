# MLD (MFi) Player
[![DeepWiki](https://deepwiki.com/badge.svg)](https://deepwiki.com/Magstic/MLD_Player)

MLD Player, plays MLD(MFi) melody via MIDI stream. 

---

## Overview

MLD (MFi) is NTT Docomo's ringtone format.

MLD Player uses MIDI to play MLD melodies. Its final sound depends on the General MIDI sound set or SoundFont provided by the host environment.

MFi2MIDI conversion is inherently **lossy**. As a result, this project does not attempt to emulate the original sound chips used by mobile phones.

However, the wide range of available SF2 SoundFonts can still provide many different ways to render and enjoy MFi music.


## MFi Support

| MFi | Support |
|---|---|
| MFi 1 | `██████████` ~99% |
| MFi 2 | `██████████` ~99% |
| MFi 3 | `█████████▊` ~98% |
| MFi 4 | `█████████▊` ~97% |
| MFi 5 | `█████████▌` ~95% |


## Play

Java 8, and Open GUI of Double-click the JAR!


### CLI

```
java -jar mld-player.jar <file.mld>
java -jar mld-player.jar <file.mld> --fuetrek            use Fuetrek instruments
java -jar mld-player.jar <file.mld> --rohm <0-4>         select a ROHM sound set
java -jar mld-player.jar <file.mld> --output <dir>       AUTO export to <dir>/MFiExport
java -jar mld-player.jar <file.mld> --loop [n|infinite]  repeat the completed track
```


### SoundFonts

This software supports customizing SF2 using:
- [FluidSynth](https://www.fluidsynth.org/)（Win / Linux / Mac）

---

## Build

[Apache Ant](https://ant.apache.org/)

```bash
ant
```


## Tree

[docs/tree.md](docs/tree.md)

---

## Thanks

**[L-Garden](https://magstic.art/2026/01/08/13/)**: Especially Mr. Scirocco, whose BGM compositions drove me to complete this project.

**[ChatGPT](https://chatgpt.com/)**: Reverse engineering. 5.4: 80% Melody /  5.6 Sol: 20% Melody, 90% Sampling / 6 Astra: 10% Sampling.

**[Keitai Archive](https://keitaiarchive.org/)**: Preserved a massive collection of Keitai games.

**[PSMPlayer](https://www.vector.co.jp/soft/win95/net/se211027.html)**: Provides a relatively accurate MLD → MIDI instrument mapping.

---

## About

A clean-room reimplementation based on reverse-engineering of the MFi SoundLib and PSMPlayer.

This project is AI-driven, so I cannot guarantee future updates.

Even so, it still has value... perhaps. If any part of this project inspires you, that is enough.

---

## License

MIT
