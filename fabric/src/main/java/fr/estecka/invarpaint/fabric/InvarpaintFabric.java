package fr.estecka.invarpaint.fabric;

import fr.estecka.invarpaint.InvarpaintMod;
import fr.estecka.invarpaint.config.Command;
import fr.estecka.invarpaint.core.PaintingPickEvent;
import fr.estecka.invarpaint.loot.InvarpaintLoot;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.player.PlayerPickItemEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tk.estecka.invarpaint.stockbook.AStockbookHandler;
import tk.estecka.invarpaint.stockbook.StockbookItem;
import tk.estecka.invarpaint.stockbook.VariantCollectionComponent;

/**
 * Entrypoint Fabric della mod unita.
 * Stesse registrazioni degli entrypoint originali delle due mod.
 */
public final class InvarpaintFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        InvarpaintMod.init(new FabricPlatform());

        // Invariable Paintings
        InvarpaintLoot.Register();
        CommandRegistrationCallback.EVENT.register(Command.ID, Command::RegisterWith);
        PlayerPickItemEvents.ENTITY.register(PaintingPickEvent::onPickItemFromEntity);
        var mod = FabricLoader.getInstance().getModContainer(InvarpaintMod.MODID).get();
        ResourceLoader.registerBuiltinPack(
            Identifier.fromNamespaceAndPath(InvarpaintMod.MODID, "looting"),
            mod,
            PackActivationType.DEFAULT_ENABLED
        );

        // Collector's Stockbook
        VariantCollectionComponent.Register();
        StockbookItem.ITEM = tk.estecka.invarpaint.stockbook.mixin.IItemsMixin.callRegisterItem(
            net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, StockbookItem.ID),
            StockbookItem::new, new net.minecraft.world.item.Item.Properties().stacksTo(1));
        var stockbook = StockbookItem.ITEM;
        AStockbookHandler.Register();
        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("tools_and_utilities")))
            .register(entries -> {
                entries.insertAfter(Items.WRITABLE_BOOK, stockbook);
                ItemStack fullBook = StockbookItem.CreateCompleteBook(entries.getContext().holders());
                if (fullBook != null)
                    entries.insertAfter(stockbook, fullBook);
            });
    }
}
