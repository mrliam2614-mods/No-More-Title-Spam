# Troubleshooting

## Java or Gradle does not start

IntelliJ's Gradle JVM and the terminal's `JAVA_HOME` are separate. Check `java -version` and `$env:JAVA_HOME` in PowerShell. Use JDK 25 for Gradle and install JDK 17/21 for older target toolchains. The one-time setup can run directly with Java 17 or later before Gradle is initialized. If the official Gradle wrapper has not been generated, the included bootstrap downloads the pinned distribution and verifies its SHA-256 checksum.

## Generated modules are missing

The descriptors under `gradle/generated/` are ignored by Git and generated automatically by the root settings script after initialization. Reload Gradle from the root. If an old descriptor persists after an upgrade, stop the affected development run, run `cleanGenerated` on its own, then reload Gradle. The task preserves game data. Do not edit generated build scripts.

## Incorrect class or Mixin selected

Check the loader-specific source directory and the override precedence in [version management](version-management.md). Override the same relative Java path, and register the Mixin configuration on the correct loader only. Read the per-target compiler and game logs.

## External libraries cannot be resolved

Verify the published version and repository URL. For local artifacts, use `libraries_repository=mavenLocal` after `publishToMavenLocal`. If no libraries are needed, leave `embedded_libraries` empty. Do not add source copies of the external library to Commons.

## Spigot matrix failure

Inspect `build/reports/spigot-compatibility/summary.tsv` and the profile log. Check the Spigot coordinate, toolchain and optional PacketEvents version. Reproduce a single profile with `testSpigot -PspigotTarget=<version>`. Distinguish dependency resolution errors, compiler errors and test failures. Do not declare that release compatible solely because a different profile passed.
