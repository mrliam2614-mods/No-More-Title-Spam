package net.mrliam2614.nomoretitlespam.platform;
import net.neoforged.fml.common.Mod;
import net.mrliam2614.nomoretitlespam.ModBootstrap;
@Mod(net.mrliam2614.nomoretitlespam.ModConstants.ID)
public final class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(){ ModBootstrap.initialize(new NeoForgePlatform()); }
}
