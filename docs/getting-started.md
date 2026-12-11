# Development environment

Open the repository root as a Gradle project in IntelliJ IDEA. Use JDK 25 for the Gradle JVM; install JDK 17 and JDK 21 as additional toolchains. The selected Minecraft target determines the Java compiler used for that target.

In `gradle.properties`, set `ide_target` to a configured target, for example `fabric-1.21.1`. Reload the Gradle project after changing it. Gradle regenerates the standalone target descriptors under `gradle/generated/` during settings evaluation, including on a fresh clone. These descriptors are not source files and must not be committed.

For a server-only project, set `mod_enabled=false` and `spigot_enabled=true`. For a client-only mod, leave `spigot_enabled=false`. Disabled editions are not built or imported as Gradle projects. Their source directories remain available if the project gains another edition later.

Continue with [development](development.md) and [build and testing](building.md).
