package fr.estecka.invarpaint;

import java.nio.file.Path;

/**
 * Servizi che cambiano tra Fabric e NeoForge.
 * Il codice originale usava FabricLoader direttamente: qui le stesse
 * domande passano da questa interfaccia, implementata nei due loader.
 */
public interface Platform {
    /** Nome leggibile del loader attivo: "Fabric" oppure "NeoForge". */
    String loaderName();

    /** True se un'altra mod con questo id e caricata. */
    boolean isModLoaded(String modId);

    /** Cartella config del gioco. */
    Path configDir();

    /** True in ambiente di sviluppo, false nel gioco normale. */
    boolean isDevelopmentEnvironment();
}
