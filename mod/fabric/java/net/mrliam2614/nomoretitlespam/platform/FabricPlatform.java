package net.mrliam2614.nomoretitlespam.platform;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.mrliam2614.nomoretitlespam.Platform;
import java.nio.file.Path;
final class FabricPlatform implements Platform {
    public String loader(){return "fabric";}
    public Path configDirectory(){return FabricLoader.getInstance().getConfigDir();}
    public Side side(){return FabricLoader.getInstance().getEnvironmentType()==EnvType.CLIENT?Side.CLIENT:Side.SERVER;}
}
