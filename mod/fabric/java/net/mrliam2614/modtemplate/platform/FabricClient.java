package net.mrliam2614.modtemplate.platform;
import net.fabricmc.api.ClientModInitializer;
import net.mrliam2614.modtemplate.ModBootstrap;
public final class FabricClient implements ClientModInitializer {
    public void onInitializeClient(){ ModBootstrap.initialize(new FabricPlatform()); }
}
