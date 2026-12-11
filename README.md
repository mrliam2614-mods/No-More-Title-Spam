# MrLiam2614 Mod Template

A Gradle template for Minecraft mods targeting Fabric, Forge and NeoForge, with an optional Spigot plugin. Platform-neutral Java belongs in `commons`; the Minecraft and server adapters have separate source trees.

## Create a project

1. On GitHub, select **Use this template** and create a repository.
2. Clone it in IntelliJ IDEA and open the repository root.
3. Set the Gradle JVM to JDK 25. Install JDK 17 and 21 for older game targets.
4. Run the one-time setup from the terminal in the project root.

For a client mod:

```powershell
.\gradlew.bat initMod -PnewModId=examplemod "-PnewModName=Example Mod" -PnewEnvironment=client
```

For a mod with a Spigot edition, add `-PnewSpigot=true`. For a server plugin only, also pass `-PnewModEnabled=false` and use `-PnewEnvironment=server`.

The setup can also run directly without loading Gradle or Minecraft dependencies, using Java 17 or newer:

```powershell
java .\template\Setup.java examplemod "Example Mod" client true true
```

The final arguments select the environment, the Spigot edition and the mod edition. The setup rewrites the package and project identity, replaces this README with a project README, removes the old empty package directories and deletes `template/`. It never commits or stages files. Reload Gradle and make the initial setup commit yourself before developing features.

## Template maintenance

The root build uses Gradle 9.8.2. The archive includes a checksum-verifying bootstrap rather than the official wrapper JAR. Before publishing the template on GitHub, run the root `wrapper` task twice using the Gradle JVM, then commit the resulting `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar` and properties. This is a one-time maintenance task, not part of new mod setup. The bootstrap file can be removed after the official wrapper scripts have been generated.

## Source layout

```
commons/            Java shared by mods and plugins
mod/shared/         Minecraft code shared by all mod loaders
mod/fabric/         Fabric entry points, events, metadata and resources
mod/forge/          Forge-specific code and resources
mod/neoforge/       NeoForge-specific code and resources
mod/compatibility/  overrides for actual Minecraft API differences
spigot/             server adapter, resources, tests and API matrix
gradle/             permanent build scripts and pinned target definitions
template/           one-time setup; removed after initialization
```

The mod matrix contains 74 configured loader/version targets. Spigot uses one release baseline (1.19.2, Java 17) and 28 API verification profiles. These are configured build targets, not a guarantee of runtime compatibility.

## Gradle tasks

Use `buildVersion`, `testVersion`, `runClient` and `runServer` for the selected IDE target. Use `buildAllVersions` and `testAllVersions` for the matrix. Spigot has its own `buildSpigot`, `testSpigot` and `testSpigotAllVersions` tasks. `cleanGenerated` resets generated Gradle modules while retaining local game data. The build and testing guide lists all options.

The repository bootstrap workflow is retained: in the configured GitHub organization, it creates `DEV` when a new default branch is first pushed. No workflow runs during local setup.

See [development](docs/development.md), [build and testing](docs/building.md), [version management](docs/version-management.md), [Spigot](docs/spigot.md) and [external libraries](docs/using-libraries.md).
