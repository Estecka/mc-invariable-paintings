package fr.estecka.invarpaint;

import fr.estecka.invarpaint.config.Config;
import fr.estecka.invarpaint.config.ConfigIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Stato comune della mod unita (Invariable Paintings + Stockbook).
 * L'avvio vero sta nella glue Fabric/NeoForge, che chiama init().
 */
public class InvarpaintMod
{
	static public final String MODID = "invarpaint";
	static public final Logger LOGGER = LoggerFactory.getLogger(MODID);

	static public ConfigIO IO;
	static public final Config CONFIG = new Config();
	static public Platform PLATFORM;

	static public void init(Platform platform){
		PLATFORM = platform;
		IO = new ConfigIO(platform.configDir().resolve("invarpaint.properties"));
		IO.TryGetIfExists(CONFIG);
	}

	static public boolean IsNokebabInstalled(){
		return PLATFORM != null && PLATFORM.isModLoaded("no-kebab");
	}
}
