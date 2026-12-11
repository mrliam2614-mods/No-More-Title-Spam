import java.io.*;
import java.net.URI;
import java.net.http.*;
import java.nio.file.*;
import java.security.*;
import java.time.Duration;
import java.util.*;
import java.util.zip.*;

/** Minimal bootstrap until the official Gradle wrapper is generated with `gradlew wrapper`. */
public class Bootstrap {
    private static final String VERSION="9.8.2";
    private static final String SHA256="21bd5da2de49b642904077f38c0efdc7778e92b3ed0889392dca61b97e389607";
    public static void main(String[] args) throws Exception {
        if(args.length==0) throw new IllegalArgumentException("Project directory missing");
        Path root=Path.of(args[0]).toAbsolutePath().normalize();
        if(Runtime.version().feature()<25) throw new IllegalStateException("Use JDK 25 for Gradle/Loom; install JDK 17 and 21 for older game targets.");
        String configured=System.getenv("GRADLE_USER_HOME");
        Path home=(configured==null||configured.isBlank()?Path.of(System.getProperty("user.home"),".gradle"):Path.of(configured)).toAbsolutePath();
        Path base=home.resolve("template-bootstrap").resolve(VERSION);Files.createDirectories(base);
        Path dist=base.resolve("gradle-"+VERSION), marker=dist.resolve(".verified-template-distribution");
        boolean win=System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("windows");
        Path exe=dist.resolve("bin").resolve(win?"gradle.bat":"gradle");
        try(var channel=java.nio.channels.FileChannel.open(base.resolve("install.lock"),StandardOpenOption.CREATE,StandardOpenOption.WRITE);var lock=channel.lock()) {
            if(!Files.isRegularFile(exe)||!Files.isRegularFile(marker)||!Files.readString(marker).equals(SHA256)) {
                Path archive=base.resolve("distribution.zip");
                if(!Files.isRegularFile(archive)||!digest(archive).equals(SHA256)) {
                    Files.deleteIfExists(archive); Path part=base.resolve("distribution.part");Files.deleteIfExists(part);
                    var req=HttpRequest.newBuilder(URI.create("https://services.gradle.org/distributions/gradle-"+VERSION+"-bin.zip")).timeout(Duration.ofMinutes(15)).build();
                    System.out.println("Downloading Gradle "+VERSION+" (SHA-256 verified)...");
                    var response=HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).connectTimeout(Duration.ofSeconds(30)).build().send(req,HttpResponse.BodyHandlers.ofFile(part));
                    if(response.statusCode()!=200||!digest(part).equals(SHA256)) {Files.deleteIfExists(part);throw new IOException("Gradle download or SHA-256 verification failed");}
                    Files.move(part,archive,StandardCopyOption.REPLACE_EXISTING);
                }
                Path temp=Files.createTempDirectory(base,"extract-");
                try {
                    try(var zip=new ZipInputStream(Files.newInputStream(archive))) { ZipEntry e; while((e=zip.getNextEntry())!=null){
                        Path out=temp.resolve(e.getName()).normalize();if(!out.startsWith(temp))throw new IOException("Unsafe archive path");
                        if(e.isDirectory())Files.createDirectories(out);else {Files.createDirectories(out.getParent());Files.copy(zip,out,StandardCopyOption.REPLACE_EXISTING);}
                    }}
                    Path extracted=temp.resolve("gradle-"+VERSION);
                    if(!Files.isRegularFile(extracted.resolve("bin/gradle")))throw new IOException("Incomplete Gradle archive");
                    if(Files.exists(dist))deleteTree(dist);Files.move(extracted,dist);
                    if(!win&&!exe.toFile().setExecutable(true,false))throw new IOException("Cannot make Gradle executable");
                    Files.writeString(marker,SHA256);
                }finally{deleteTree(temp);}
            }
        }
        List<String> cmd=new ArrayList<>(); if(win) {cmd.add("cmd.exe");cmd.add("/d");cmd.add("/c");cmd.add("call");}cmd.add(exe.toString());
        cmd.add("-p");cmd.add(root.toString());cmd.addAll(Arrays.asList(args).subList(1,args.length));
        System.exit(new ProcessBuilder(cmd).directory(root.toFile()).inheritIO().start().waitFor());
    }
    private static String digest(Path file)throws Exception {
        MessageDigest md=MessageDigest.getInstance("SHA-256");try(var input=Files.newInputStream(file)){byte[] bytes=new byte[65536];int n;while((n=input.read(bytes))!=-1)md.update(bytes,0,n);}return HexFormat.of().formatHex(md.digest());
    }
    private static void deleteTree(Path root)throws IOException {if(!Files.exists(root))return;try(var paths=Files.walk(root)){for(Path p:paths.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}}
}
