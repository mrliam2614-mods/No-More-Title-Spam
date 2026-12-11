package net.mrliam2614.modtemplate.platform;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.mrliam2614.modtemplate.ModBootstrap;
public final class FabricServer implements DedicatedServerModInitializer {
    public void onInitializeServer(){ ModBootstrap.initialize(new FabricPlatform()); }
}
