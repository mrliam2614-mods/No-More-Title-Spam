package net.mrliam2614.nomoretitlespam.platform;
import net.fabricmc.api.ModInitializer;
import net.mrliam2614.nomoretitlespam.ModBootstrap;
public final class FabricEntrypoint implements ModInitializer {
    public void onInitialize(){ ModBootstrap.initialize(new FabricPlatform()); }
}
