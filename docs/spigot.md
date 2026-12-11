# Spigot edition

Set `spigot_enabled=true` in the root `gradle.properties` to enable the server project. The server adapter is separate from the mod loaders and uses the same Commons sources. Use only Bukkit/Spigot APIs unless the plugin explicitly requires Paper. A Spigot API plugin can generally run on Paper and Purpur, but runtime compatibility still needs verification.

The release baseline is Spigot 1.19.2, Java 17 and `api-version: 1.19`. Keep the production code compatible with that API to distribute one server JAR. `spigot/targets.properties` lists each configured API profile, its compiler level, descriptor API version and optional PacketEvents version. `spigot_packetevents=true` adds PacketEvents as a compile-only dependency and declares it in `plugin.yml`; server administrators must install a compatible PacketEvents plugin separately. The template does not assume that a PacketEvents release supports every API profile until tested.

```powershell
.\gradlew.bat buildSpigot
.\gradlew.bat testSpigot
.\gradlew.bat testSpigotAllVersions
.\gradlew.bat testSpigotAllVersions -PspigotTestTargets=1.19.2,1.21.1,26.4
```

The matrix compiles the same sources against each selected Spigot API and executes Commons and server unit tests. It forces the selected Spigot dependency so a transitive dependency cannot silently upgrade the API. Every profile is checked even if an earlier one fails. The overall task fails if any profile fails. Reports are under `build/reports/spigot-compatibility/`; each profile has a log and `summary.tsv` records the results. Test outputs are isolated in `spigot/build/compatibility/<version>/`. The matrix does not replace the published JAR.

If an API genuinely needs different sources, place the replacements under `spigot/compatibility/<version>/main/java` (and `main/resources`, `test/java`, `test/resources`). Match the relative path of the base class. Build a separate profile only if necessary:

```powershell
.\gradlew.bat buildSpigot -PspigotTarget=1.21.1
```

That artifact is placed in its own profile directory. A successful compile against an override does not prove that the 1.19.2 baseline binary runs on that profile. Neither compilation nor unit tests check binary linkage, plugin initialization, packet behavior or server startup. Test the actual baseline JAR on representative real Spigot/Paper/Purpur servers before declaring runtime support.
