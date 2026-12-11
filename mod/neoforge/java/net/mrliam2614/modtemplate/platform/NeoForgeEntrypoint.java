package net.mrliam2614.modtemplate.platform;
import net.neoforged.fml.common.Mod;
import net.mrliam2614.modtemplate.ModBootstrap;
@Mod(net.mrliam2614.modtemplate.ModConstants.ID)
public final class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(){ ModBootstrap.initialize(new NeoForgePlatform()); }
}
