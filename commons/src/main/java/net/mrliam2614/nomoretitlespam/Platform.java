package net.mrliam2614.nomoretitlespam;

import java.nio.file.Path;

/** The loader-specific services used by this mod. */
public interface Platform {
    enum Side { CLIENT, SERVER }
    String loader();
    Path configDirectory();
    Side side();
}
