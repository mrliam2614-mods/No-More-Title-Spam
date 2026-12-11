# Build and testing

Run commands from the repository root. The examples use PowerShell on Windows; on Linux and macOS, use `./gradlew` instead of `.\gradlew.bat`.

## Daily development

Set `ide_target` in `gradle.properties` and reload the Gradle project in IntelliJ. Single-target tasks use that target unless you provide a filter. The root task list has no per-version tasks; use these commands instead.

```powershell
.\gradlew.bat buildVersion
.\gradlew.bat testVersion
.\gradlew.bat runClient
.\gradlew.bat runServer
```

To select a different target without changing your IDE configuration:

```powershell
.\gradlew.bat buildVersion -Ptarget=fabric-1.21.1
.\gradlew.bat testVersion -Ptarget=neoforge-1.21.1
.\gradlew.bat runClient -Ptarget=fabric-1.19.2
```

`runServer` starts the selected mod development server, not a Spigot server. Client-only features must not register on a dedicated server. A single-target command must resolve to exactly one target if filters are supplied. Use `listTargets` to see available target IDs and, when enabled, the Spigot profiles.

## Build and test the matrix

```powershell
.\gradlew.bat listTargets
.\gradlew.bat buildAllVersions
.\gradlew.bat buildAllVersions -Ploader=fabric
.\gradlew.bat buildAllVersions -Pmc=1.21.1
.\gradlew.bat testAllVersions
.\gradlew.bat testAllVersions -Ploader=forge,neoforge
.\gradlew.bat bundleAllVersions
```

The filters `-Ploader`, `-Pmc` and `-Ptarget` accept comma-separated values and can be combined. Without filters, matrix tasks use every configured mod target. Each target runs in an independent Gradle build, preventing incompatible loader plugins from sharing a classpath. Both matrix operations attempt all selected targets, report the failed targets and fail overall if any invocation fails. `buildAllVersions` compiles, runs tests and verifies release JARs; there is no separate verification matrix task. `bundleAllVersions` builds the selected targets and packages their release JARs into a ZIP, not a universal mod.

## Commons and Spigot

```powershell
.\gradlew.bat testCommons
.\gradlew.bat buildCommons
.\gradlew.bat buildSpigot
.\gradlew.bat testSpigot
.\gradlew.bat testSpigotAllVersions
```

Spigot tasks appear only when `spigot_enabled=true`. The default release is one Spigot 1.19.2/Java 17 JAR. See [Spigot](spigot.md) for the separate API compatibility matrix. The standard Gradle root `build` covers Commons and the enabled server edition. Use `buildVersion` or `buildAllVersions` for Minecraft mod releases.

## Clean generated modules

Stop active game development runs before cleaning. Run the following command on its own, then reload Gradle in IntelliJ:

```powershell
.\gradlew.bat cleanGenerated
```

It removes generated build descriptors, build outputs and Gradle caches under `gradle/generated/` and removes empty target directories. It preserves `run/`, worlds, configurations and other game data. The next Gradle sync or mod build recreates the descriptors. Do not combine `cleanGenerated` and a mod build in the same invocation: settings evaluation happens before task execution. The ordinary `clean` task removes root and enabled subproject build outputs, not the independent generated modules.

## Output

Final release JARs are named `<mod_id>-<mod_version>.jar`. Minecraft versions and loaders appear in directories, not the filename:

```
build/distributions/
  mod/fabric/1.21.1/examplemod-1.0.0.jar
  mod/forge/1.21.1/examplemod-1.0.0.jar
  mod/neoforge/1.21.1/examplemod-1.0.0.jar
  spigot/examplemod-1.0.0.jar
```

Publish only these outputs. Internal development and unshaded JARs in module build directories are not release artifacts. If a separate server profile is explicitly selected, its release output is written to `build/distributions/spigot/<profile>/` instead. A failed build must not be interpreted as a successful release because an older artifact exists; check the task result and rebuild before publishing.

JUnit tests in Commons run for every mod target and Spigot profile. Compilation and unit tests do not replace launching Minecraft to verify mixin application, events, resource loading and rendering.
