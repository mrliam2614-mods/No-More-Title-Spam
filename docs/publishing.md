# Release procedure

Update `mod_version` in `gradle.properties` and write release notes describing the user-visible changes. Use immutable versions of external libraries. Run `testCommons`, the relevant mod builds and the Spigot matrix if the server edition is enabled. Test the actual release JARs in-game before listing the corresponding versions as supported.

Use `buildAllVersions` with the filters appropriate to the release. Upload each file from `build/distributions/mod/<loader>/<minecraft>/` to the corresponding Modrinth or CurseForge project version, selecting only the verified loader and game versions. Files with the same name in different directories are separate artifacts. Do not overwrite one by flattening the directories. `bundleAllVersions` is a ZIP for transport, not a mod to install.

Publish the Spigot release from `build/distributions/spigot/` to the separate server plugin project. Add the required PacketEvents dependency in the project listing if enabled. The default release JAR targets the minimum API; advertise only the versions checked with that binary. Do not upload the matrix test outputs.

A single loader-independent, all-Minecraft-version JAR is not a general release format: mapped class names, bytecode levels, metadata and injection targets can differ. A particular mod may support multiple versions with the same binary after testing, but this template does not merge incompatible binaries. Keep the Spigot and mod releases separate.

The template does not configure automatic publication or store credentials. If adding CI or publishing tasks, keep tokens in the CI secret store and preserve the loader/version output paths.
