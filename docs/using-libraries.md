# External libraries

The Mod Template contains no library source modules. The `mrliam2614-libraries` repository builds Java 17 binary artifacts and publishes them to a Maven-compatible repository using Gradle. Consumers use fixed artifact versions. The Maven repository is a package hosting format; the project does not use Maven as a build tool.

## Local development

Run `gradlew.bat publishToMavenLocal` from the `mrliam2614-libraries` repository. In the mod's root `gradle.properties`, set:

```properties
libraries_repository=mavenLocal
libraries_version=1.0.0
embedded_libraries=core,config
```

Use the same version as `library_version` in `mrliam2614-libraries`. Reload the Gradle project in IntelliJ. After republishing the same version locally, use `gradlew.bat buildVersion -Ptarget=fabric-1.21.1 --refresh-dependencies` to refresh the resolved artifacts. For releases, use an immutable published version and a remote repository.

## Enable a library from a remote repository

After publishing the library artifacts, edit the mod's root `gradle.properties`:

```properties
libraries_repository=https://your-package-host.example/releases
libraries_version=1.0.0
embedded_libraries=core,config
```

Replace the example URL with the actual repository endpoint. For local development, a relative path to a published repository directory is also accepted. Leave `embedded_libraries` empty if this mod does not need the libraries. For private repositories, set `libraries_user` and `libraries_password` in your user-level `~/.gradle/gradle.properties`, not the Git checkout.

Use the stable API packages in source:

```java
import net.mrliam2614.libraries.config.ConfigKey;
import net.mrliam2614.libraries.config.ConfigStore;
```

The selected artifacts are on the compile and development runtime classpaths of Commons and the enabled mod and Spigot editions. The release build embeds only those libraries after the loader's normal production packaging step (or during Spigot release packaging). Shadow relocates their packages and references to `<mod_package>.internal.libraries` to avoid collisions with other mods. Do not register these Java libraries as required loader mods; they have no mod metadata. Do not publish the unshaded development JAR when libraries are enabled.

To update, change `libraries_version` to a published version, reload Gradle and run target tests and builds. Check the library changelog for API changes. Do not rewrite imports to the relocated package: relocation is a release packaging operation. The repository URL is intentionally unset in the template until a real endpoint is supplied.

Refer to the Config API documentation in `mrliam2614-libraries` for configuration creation, runtime changes and migrations.
