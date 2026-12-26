package fr.estecka.invarpaint.fabric.client;

import fr.estecka.invarpaint.InvarpaintMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import tk.estecka.invarpaint.stockbook.StockbookScreen;

/** Entrypoint client Fabric: resourcepack CIT e schermata Stockbook. */
public final class InvarpaintFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        var mod = FabricLoader.getInstance().getModContainer(InvarpaintMod.MODID).get();
        ResourceLoader.registerBuiltinPack(
            Identifier.fromNamespaceAndPath(InvarpaintMod.MODID, "vanilla-cit"),
            mod,
            PackActivationType.DEFAULT_ENABLED
        );
        StockbookScreen.Register();
    }
}
