package net.mrliam2614.nomoretitlespam.platform;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.loading.FMLEnvironment;
import net.mrliam2614.nomoretitlespam.Platform;
import java.nio.file.Path;
final class NeoForgePlatform implements Platform {
    public String loader(){return "neoforge";}
    public Path configDirectory(){return FMLPaths.CONFIGDIR.get();}
    public Side side(){return FMLEnvironment.getDist().isClient()?Side.CLIENT:Side.SERVER;}
}
