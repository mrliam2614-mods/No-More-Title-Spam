# Verification status

## Configuration

This revision retains the version pins from the supplied original project. The matrix has 74 mod targets (28 Fabric, 26 Forge and 20 NeoForge) and 28 Spigot API profiles. Spigot defaults to the 1.19.2 API and Java 17 when enabled. A configured target is not a claim of runtime compatibility.

The original repository bootstrap workflow is retained. Git history, IDE state, build outputs and generated modules from the supplied archive are not distributed.

## Checks performed

- Executed the one-time setup using Java 21 in Java 17 source mode on three fresh copies: mod only, mod with Spigot, and Spigot only. Verified package renaming, edition flags, removal of the setup directory, and retention of the repository bootstrap workflow.
- Compiled the Commons and loader-neutral mod sources using `javac --release 17` after each setup.
- Counted the configured loader/version targets and verified that the Spigot profiles match the 28 Minecraft versions in the matrix.
- Checked the `.gitignore` rules with `git check-ignore` in a temporary local repository. Verified that generated modules, build outputs, run data and IDE files are ignored, while source files, Gradle scripts, the wrapper path and the workflow are not ignored.
- Checked relative Markdown links, including the project README after its intended relocation during setup.
- Reviewed root task registration: there are no per-target root tasks. Matrix operations invoke standalone Gradle builds with target filters. The cleanup task is scoped to generated Gradle descriptors, build outputs and local Gradle caches; it does not remove development run directories. Cleanup-only invocations skip generation in settings.

## Pending verification

Gradle is not installed in the verification environment, and network access to dependency repositories is unavailable. Consequently, the Gradle task implementation, cleanup execution, IDE import, JUnit tests, loader/API compilation and actual game runs have not been executed here. Run these checks on a development machine before relying on the template for a release.

Neither the supplied original archive nor this environment contains the official Gradle wrapper JAR. The included launcher and pinned checksum-verifying bootstrap are retained. Generate the official wrapper in the original template before publishing it for immediate use by IntelliJ and CI (see the README).
