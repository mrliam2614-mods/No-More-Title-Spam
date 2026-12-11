package net.mrliam2614.modtemplate.platform;
import net.fabricmc.api.ModInitializer;
import net.mrliam2614.modtemplate.ModBootstrap;
public final class FabricEntrypoint implements ModInitializer {
    public void onInitialize(){ ModBootstrap.initialize(new FabricPlatform()); }
}
