package net.mrliam2614.nomoretitlespam;

public final class ModBootstrap {
    private ModBootstrap() {}

    public static void initialize(Platform platform) {
        if (!supports(environment(), platform.side())) return;
        System.getLogger(ModConstants.ID).log(System.Logger.Level.DEBUG,
                "Initialized on " + platform.loader());
        // Register this mod's features here.
    }

    private static String environment() {
        try (var in = ModBootstrap.class.getResourceAsStream("mod-info.properties")) {
            if (in == null) throw new IllegalStateException("Missing mod-info.properties");
            var properties = new java.util.Properties();
            properties.load(in);
            return properties.getProperty("environment");
        } catch (java.io.IOException ex) {
            throw new java.io.UncheckedIOException(ex);
        }
    }

    static boolean supports(String environment, Platform.Side side) {
        return environment.equals("both") || environment.equalsIgnoreCase(side.name());
    }
}
