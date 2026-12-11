import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import javax.lang.model.SourceVersion;

/** One-time initialization. Run from the root of a freshly cloned template. */
public class Setup {
    private static final Path ROOT = Path.of("").toAbsolutePath().normalize();
    private static final String PLACEHOLDER = "modtemplate";

    public static void main(String[] args) throws IOException {
        if (args.length < 2 || args.length > 5) {
            throw new IllegalArgumentException("Usage: java template/Setup.java <id> <name> [both|client|server] [spigot:true|false] [mod:true|false]");
        }
        String id = args[0], name = args[1].strip();
        String environment = args.length > 2 ? args[2] : "both";
        boolean spigot = args.length > 3 && flag(args[3]);
        boolean mod = args.length < 5 || flag(args[4]);
        if (!id.matches("[a-z][a-z0-9_]{1,63}") || SourceVersion.isKeyword(id) || id.equals(PLACEHOLDER)) {
            throw new IllegalArgumentException("Use a valid Java identifier for the mod ID (lowercase letters, digits, underscores)." );
        }
        if (name.isBlank() || name.contains("\n") || name.contains("\r") || name.contains("\\") || name.contains("\0")) {
            throw new IllegalArgumentException("Invalid display name.");
        }
        if (!Set.of("both", "client", "server").contains(environment) || (!mod && !spigot)) {
            throw new IllegalArgumentException("Select a valid environment and at least one edition.");
        }
        Path props = ROOT.resolve("gradle.properties");
        Path setup = ROOT.resolve("template");
        if (!Files.isRegularFile(props) || !Files.isRegularFile(setup.resolve("Setup.java")) ||
                !Files.isRegularFile(ROOT.resolve("settings.gradle"))) {
            throw new IllegalStateException("Run setup from the project root.");
        }
        String original = Files.readString(props);
        Properties meta = new Properties();
        meta.load(new StringReader(original));
        String oldPackage = meta.getProperty("mod_package", "");
        String group = meta.getProperty("mod_group", "");
        if (!PLACEHOLDER.equals(meta.getProperty("mod_id")) || !oldPackage.equals(group + "." + PLACEHOLDER) || !SourceVersion.isName(group)) {
            throw new IllegalStateException("Setup is only supported on a fresh template.");
        }
        String pkg = group + "." + id;
        String oldPath = oldPackage.replace('.', '/'), newPath = pkg.replace('.', '/');
        record Edit(Path from, Path to, String contents) {}
        List<Edit> edits = new ArrayList<>();
        Set<Path> destinations = new HashSet<>();
        for (String dir : List.of("commons/src", "mod", "spigot/src", "spigot/compatibility")) {
            Path base = ROOT.resolve(dir);
            if (!Files.isDirectory(base)) continue;
            try (var paths = Files.walk(base)) {
                for (Path from : paths.filter(Files::isRegularFile).toList()) {
                    String rel = ROOT.relativize(from).toString().replace('\\', '/');
                    String extension = from.getFileName().toString();
                    if (!(extension.endsWith(".java") || extension.endsWith(".json") || extension.endsWith(".properties") ||
                            extension.endsWith(".yml") || extension.endsWith(".toml") || extension.endsWith(".gradle"))) continue;
                    Path to = ROOT.resolve(rel.replace(oldPath + "/", newPath + "/"));
                    String contents = Files.readString(from).replace(oldPackage, pkg);
                    if (extension.equals("ModConstants.java")) contents = contents.replace("\"modtemplate\"", "\"" + id + "\"");
                    if (!to.equals(from) && Files.exists(to)) throw new IllegalStateException("Destination already exists: " + to);
                    if (!destinations.add(to)) throw new IllegalStateException("Duplicate destination: " + to);
                    if (!to.equals(from) || !contents.equals(Files.readString(from))) edits.add(new Edit(from, to, contents));
                }
            }
        }
        Map<String,String> replacements = new LinkedHashMap<>();
        replacements.put("mod_id", id);
        replacements.put("mod_name", name);
        replacements.put("mod_package", pkg);
        replacements.put("mod_environment", environment);
        replacements.put("mod_enabled", Boolean.toString(mod));
        replacements.put("spigot_enabled", Boolean.toString(spigot));
        List<String> lines = new ArrayList<>();
        Set<String> keys = new HashSet<>();
        for (String line : original.split("\\R")) {
            int equals = line.indexOf('=');
            String key = equals >= 0 ? line.substring(0, equals).strip() : "";
            if (replacements.containsKey(key)) {
                if (keys.add(key)) lines.add(key + "=" + replacements.get(key));
            } else lines.add(line);
        }
        replacements.forEach((key,value) -> { if (!keys.contains(key)) lines.add(key + "=" + value); });
        String readme = Files.readString(setup.resolve("README.project.md")).replace("@MOD_NAME@", name)
                .replace("@EDITIONS@", mod && spigot ? "Minecraft mod and Spigot plugin" : mod ? "Minecraft mod" : "Spigot plugin");
        // Validate all destinations before changing the working tree. Do not invoke Git.
        for (Edit edit : edits) {
            Files.createDirectories(edit.to().getParent());
            Files.writeString(edit.to(), edit.contents(), StandardCharsets.UTF_8);
        }
        for (Edit edit : edits) {
            if (!edit.from().equals(edit.to())) {
                Files.delete(edit.from());
                Path parent = edit.from().getParent();
                while (!parent.equals(ROOT) && Files.isDirectory(parent)) {
                    try (var children = Files.list(parent)) { if (children.findAny().isPresent()) break; }
                    Files.delete(parent);
                    parent = parent.getParent();
                }
            }
        }
        Files.writeString(ROOT.resolve("README.md"), readme, StandardCharsets.UTF_8);
        Files.writeString(props, String.join("\n", lines) + "\n", StandardCharsets.UTF_8);
        // Only generated build descriptors and the dedicated one-time setup directory are removed.
        deleteTree(ROOT.resolve("gradle/generated"));
        deleteTree(setup);
        System.out.println("Initialized " + name + " (" + pkg + "). Reload Gradle and review the changes before your first commit.");
    }

    private static boolean flag(String value) {
        if (!Set.of("true", "false").contains(value)) throw new IllegalArgumentException("Expected true or false: " + value);
        return Boolean.parseBoolean(value);
    }

    private static void deleteTree(Path root) throws IOException {
        if (!Files.exists(root)) return;
        List<Path> paths;
        try (var walk = Files.walk(root)) { paths = walk.sorted(Comparator.reverseOrder()).toList(); }
        for (Path path : paths) Files.delete(path);
    }
}
