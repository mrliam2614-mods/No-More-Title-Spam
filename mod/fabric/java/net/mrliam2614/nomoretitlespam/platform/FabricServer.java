package net.mrliam2614.nomoretitlespam.platform;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.mrliam2614.nomoretitlespam.ModBootstrap;
public final class FabricServer implements DedicatedServerModInitializer {
    public void onInitializeServer(){ ModBootstrap.initialize(new FabricPlatform()); }
}
