package fr.estecka.invarpaint.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import tk.estecka.invarpaint.stockbook.StockbookScreen;

/** Registrazioni solo client NeoForge: schermata dello Stockbook. */
public final class NeoForgeClientSetup {
    private NeoForgeClientSetup() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener((RegisterMenuScreensEvent event) -> StockbookScreen.Register());
    }
}
