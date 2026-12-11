package net.mrliam2614.modtemplate.platform;
import net.minecraftforge.fml.common.Mod;
import net.mrliam2614.modtemplate.ModBootstrap;
@Mod(net.mrliam2614.modtemplate.ModConstants.ID)
public final class ForgeEntrypoint {
    public ForgeEntrypoint(){ ModBootstrap.initialize(new ForgePlatform()); }
}
