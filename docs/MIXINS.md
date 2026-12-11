# Mixins

Mixin is supported by Fabric, Forge and NeoForge; a Mixin is not necessarily Fabric-specific. Share a Mixin only when its mapped target, injection signature and dependencies are valid across the intended loader targets.

Place shared Mixin Java classes in `mod/shared/java/<package>/mixin/` and their JSON configuration in `mod/shared/resources/`. Set `mod_mixins` in `gradle.properties` to the comma-separated configuration filenames.

A Fabric-only Mixin belongs in `mod/fabric/java/`, with its configuration in `mod/fabric/resources/`. List that configuration in `fabric_mixins`. The same applies to `forge_mixins` and `neoforge_mixins`. Each target registers the union of the common list and its loader list. Do not register Fabric-only configurations in `mod_mixins`.

If an injection target changes between versions, replace its Java file or JSON configuration using a compatibility layer. Keep the relative path unchanged. Register a configuration only on targets where it exists. For more complex version-specific registration, extend the target metadata script explicitly.

The metadata generator registers Fabric configurations in `fabric.mod.json`, modern NeoForge configurations in `META-INF/neoforge.mods.toml`, and Forge/early NeoForge configurations via the `MixinConfigs` manifest entry. Mapping and refmap generation are loader-toolchain concerns; configure additional Mixin tooling through the loader adapter or a target hook when required. A Java compilation passing does not establish that an injection will apply. Test each affected version in-game and inspect the log for Mixin errors.
