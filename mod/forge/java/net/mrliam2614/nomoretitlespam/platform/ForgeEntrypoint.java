package net.mrliam2614.nomoretitlespam.platform;
import net.minecraftforge.fml.common.Mod;
import net.mrliam2614.nomoretitlespam.ModBootstrap;
@Mod(net.mrliam2614.nomoretitlespam.ModConstants.ID)
public final class ForgeEntrypoint {
    public ForgeEntrypoint(){ ModBootstrap.initialize(new ForgePlatform()); }
}
