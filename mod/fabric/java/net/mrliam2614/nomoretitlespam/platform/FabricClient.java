package net.mrliam2614.nomoretitlespam.platform;
import net.fabricmc.api.ClientModInitializer;
import net.mrliam2614.nomoretitlespam.ModBootstrap;
public final class FabricClient implements ClientModInitializer {
    public void onInitializeClient(){ ModBootstrap.initialize(new FabricPlatform()); }
}
