package net.mrliam2614.nomoretitlespam.platform;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.FMLPaths;
import net.mrliam2614.nomoretitlespam.Platform;
import java.nio.file.Path;
final class ForgePlatform implements Platform {
    public String loader(){return "forge";}
    public Path configDirectory(){return FMLPaths.CONFIGDIR.get();}
    public Side side(){return FMLLoader.getDist().isClient()?Side.CLIENT:Side.SERVER;}
}
