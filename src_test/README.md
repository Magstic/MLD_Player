# Test source tree

`ant jar` runs the audits listed in `build.xml` before packaging.
The audits cover decoded values, state transitions, MIDI and PCM output, and package boundaries.

`InstrumentMappingAudit` writes its MLD inputs, serialized MIDI files, and `summary.csv` to `build/instrument-mapping`.
