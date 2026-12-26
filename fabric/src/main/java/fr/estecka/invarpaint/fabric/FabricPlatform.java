package fr.estecka.invarpaint.fabric;

import fr.estecka.invarpaint.Platform;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

/** Implementazione Fabric dei servizi comuni. */
public final class FabricPlatform implements Platform {
    @Override
    public String loaderName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public Path configDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
