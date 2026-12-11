# Minecraft versions and loaders

`gradle/minecraft.properties` defines Minecraft releases, required Java versions, pinned loader versions and API families. A dash means that a target is not configured. `gradle/loaders.properties` maps each loader to its matrix column and build adapter. Use `listTargets` to inspect the active matrix.

## Source resolution

Keep a single implementation until an API difference requires an override. The following locations are considered in descending priority for each loader and Minecraft version:

1. `mod/compatibility/<loader>/<minecraft>/`
2. `mod/compatibility/shared/<minecraft>/`
3. `mod/compatibility/<loader>/variants/<alias>/`
4. `mod/compatibility/shared/variants/<alias>/`
5. `mod/compatibility/<loader>/<family>/`
6. `mod/compatibility/shared/<family>/`
7. `mod/<loader>/`
8. `mod/shared/`
9. `commons/src/main/` (or `src/test/` for tests).

Each mod layer contains `java`, `resources`, `test-java` or `test-resources`. A file with the same relative path is replaced by its highest-priority occurrence; other files are retained. Use the same package and class name in an override. Avoid overriding Commons classes: adapt their inputs at the platform boundary instead.

`mod/compatibility/variants.properties` maps exact Minecraft versions to comma-separated aliases, in priority order. The template groups NeoForge releases with the newer `FMLEnvironment.getDist()` method into `modern-fml`; they use one replacement `NeoForgePlatform.java` rather than copies per version.

For example, if a Minecraft renderer changes in 1.21.4 and 1.21.5, add an alias for both versions and put the replacement under `mod/compatibility/shared/variants/<alias>/java/`. If the change affects Fabric only, use the Fabric variant directory instead. An alias is not a runtime version range; only explicitly listed versions select it.

Optional `target.gradle` hooks are applied from the least specific layer to the most specific. Use them for target-specific dependencies or compiler settings, not general feature code.

## Add a release

Add the Minecraft version, Java requirement and verified loader coordinates to `gradle/minecraft.properties`. Add an alias or override only if needed. If Spigot has published an API for the same release, add its profile to `spigot/targets.properties`. Reload Gradle, build and test the new target, and launch it before advertising support. Verify the loader plugin versions against upstream releases when adding new game versions.

To add a loader, extend the matrix with a new column (before the family field), update the matrix parser, add a loader row and build adapter, and implement its entry point and metadata generation. The existing metadata and packaging branches explicitly know Fabric, Forge and NeoForge; adding a row alone is not sufficient.
