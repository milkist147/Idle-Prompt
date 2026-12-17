# Source recovery notes

- Input: `Idle-Prompt-1.0.33.jar` supplied for this task.
- Decompiler: CFR 0.152.
- Recovered Java source files: 19.
- Repairs applied after decompilation:
  - Restored `Method` types where CFR widened reflection variables to `GenericDeclaration`.
  - Corrected `Modifier` variables that CFR typed as `Modifier.Companion` despite reflective methods returning `Modifier`.
  - Restored the `String` type at `MutableState<String>.setValue`.
  - Updated the startup log's stale hard-coded version from 1.0.6 to 1.0.33 so it matches the extension descriptor.
- Compile verification: JDK 21 `javac --release 8` against the supplied RWML 1.0.5 game-library bundle and RWPP Client 2.2.0 extension JAR. All 19 source files compiled successfully. The resulting classes use class-file major version 52 (Java 8).
- Packaging verification: `META-INF/extension.properties` is present and preserves the original extension ID, version, entry class, dependency declaration and minimum RWML version.
- Not verified here: launching the game, loading the rebuilt JAR through RWML, and exercising every HUD/settings interaction. Those require the target game installation.

These are recovered sources, not the original authoring project. Review and game-test before treating this as a fully validated release.
