# Test source tree

`ant test` runs the audits listed in `build.xml`. `ant jar` runs the same audits before packaging.
The audits cover decoded values, state transitions, MIDI and PCM output, and package boundaries.

`InstrumentMappingAudit` writes its MLD inputs, serialized MIDI files, and `summary.csv` to `build/instrument-mapping`.
