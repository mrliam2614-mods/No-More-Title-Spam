# Project layout

Use `commons/src/main/java` for state, configuration handling, algorithms and other Java code that needs no Minecraft or Bukkit classes. Keep the Java 17 baseline. Commons is a Gradle library project for independent tests, and its sources are compiled directly into each selected distribution. There is no Commons JAR for players to install.

| Directory | Responsibility |
| --- | --- |
| `commons/src/main/java` | Platform-neutral implementation |
| `commons/src/test/java` | Platform-neutral unit tests |
| `mod/shared/java` | Minecraft implementation shared by the supported loaders |
| `mod/fabric/java` | Fabric API, events and entry points |
| `mod/forge/java` | Forge API, events and entry points |
| `mod/neoforge/java` | NeoForge API, events and entry points |
| `mod/compatibility` | Source and resource replacements for different game APIs |
| `spigot/src/main/java` | Bukkit/Spigot adapter and server-only features |
| `spigot/compatibility` | Server API-specific overrides, when needed |

Each mod source layer also supports `resources`, `test-java` and `test-resources`. Spigot and Commons use the conventional Gradle `src/main` and `src/test` directories. Build configuration lives under `gradle/`; do not put implementation code there.

The loader entry points call `ModBootstrap.initialize(Platform)`. `Platform` is a Java-only interface in Commons; the actual loader implementations belong in their loader directories. Server initialization starts from `ServerPlugin.onEnable()`. Add shared feature classes to Commons, and call them from the adapters instead of duplicating business logic. Do not put Minecraft or Bukkit imports in Commons. Use a platform interface if a shared operation needs platform-specific behavior.

## Example: a feature shared with Spigot

Create a Java class under `commons/src/main/java/<package>/feature/`. Give it plain Java inputs and outputs. Put the Minecraft event handler in `mod/shared/java` if the event is loader-independent, or in the specific loader tree if it uses that loader's event API. Put the Bukkit event listener in `spigot/src/main/java`. Both call the same Commons class. Test its behavior in `commons/src/test/java` without starting a game.

If a method or type changes between game versions, add a compatibility override for the affected adapter rather than moving the whole feature. See [version management](version-management.md).

Metadata is generated from `gradle.properties`. Update `mod_version` before a release. Keep `ModConstants.ID` in sync with `mod_id`; after initial setup, treat the identity as stable.
