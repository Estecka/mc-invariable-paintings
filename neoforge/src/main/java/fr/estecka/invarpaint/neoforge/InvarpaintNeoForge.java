package fr.estecka.invarpaint.neoforge;

import fr.estecka.invarpaint.InvarpaintMod;
import fr.estecka.invarpaint.config.Command;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import tk.estecka.invarpaint.stockbook.AStockbookHandler;
import tk.estecka.invarpaint.stockbook.StockbookItem;
import tk.estecka.invarpaint.stockbook.VariantCollectionComponent;

/**
 * Entrypoint NeoForge della mod unita.
 * Stesse registrazioni degli entrypoint originali, con gli eventi NeoForge
 * al posto di quelli Fabric. Il pick con Ctrl sta in un mixin dedicato,
 * perche NeoForge non ha un evento equivalente.
 */
@Mod(InvarpaintMod.MODID)
public final class InvarpaintNeoForge {
    public InvarpaintNeoForge(IEventBus modEventBus) {
        InvarpaintMod.init(new NeoForgePlatform());

        // Invariable Paintings + Collector's Stockbook
        // Su NeoForge i registri sono congelati nel costruttore:
        // stesse registrazioni dell'originale, via DeferredRegister.
        var lootFunctions = net.neoforged.neoforge.registries.DeferredRegister.create(
            net.minecraft.core.registries.Registries.LOOT_FUNCTION_TYPE, InvarpaintMod.MODID);
        lootFunctions.register("lock_variant_randomly",
            () -> fr.estecka.invarpaint.loot.LockVariantRandomlyLootFunction.CODEC);
        lootFunctions.register(modEventBus);

        var components = net.neoforged.neoforge.registries.DeferredRegister.create(
            net.minecraft.core.registries.Registries.DATA_COMPONENT_TYPE, InvarpaintMod.MODID);
        components.register("stockbook_content", () -> VariantCollectionComponent.TYPE);
        components.register(modEventBus);

        var menus = net.neoforged.neoforge.registries.DeferredRegister.create(
            net.minecraft.core.registries.Registries.MENU, InvarpaintMod.MODID);
        menus.register("stockbook_handler", () -> AStockbookHandler.TYPE);
        menus.register(modEventBus);

        var items = net.neoforged.neoforge.registries.DeferredRegister.createItems(InvarpaintMod.MODID);
        var stockbookDeferred = items.registerItem("stockbook", StockbookItem::new,
            () -> new net.minecraft.world.item.Item.Properties().stacksTo(1));
        items.register(modEventBus);
        modEventBus.addListener(net.neoforged.bus.api.EventPriority.LOWEST,
            net.neoforged.neoforge.registries.RegisterEvent.class, event -> {
                if (event.getRegistryKey() == net.minecraft.core.registries.Registries.ITEM)
                    StockbookItem.ITEM = stockbookDeferred.get();
            });

        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) ->
            Command.RegisterWith(event.getDispatcher(), event.getBuildContext(), event.getCommandSelection()));

        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() != net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("tools_and_utilities")))
                return;
            event.insertAfter(new ItemStack(Items.WRITABLE_BOOK), new ItemStack(StockbookItem.ITEM),
                net.minecraft.world.item.CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            ItemStack fullBook = StockbookItem.CreateCompleteBook(event.getParameters().holders());
            if (fullBook != null)
                event.insertAfter(new ItemStack(StockbookItem.ITEM), fullBook,
                    net.minecraft.world.item.CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });

        modEventBus.addListener(InvarpaintNeoForge::addPackFinders);

        if (FMLEnvironment.getDist().isClient())
            NeoForgeClientSetup.register(modEventBus);
    }

    /** Datapack loot e resourcepack CIT, attivi di default come su Fabric. */
    private static void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            event.addPackFinders(
                Identifier.fromNamespaceAndPath(InvarpaintMod.MODID, "resourcepacks/looting"),
                PackType.SERVER_DATA,
                Component.literal("Painting Loot"),
                defaultEnabledSource(),
                false,
                Pack.Position.TOP
            );
        } else if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            event.addPackFinders(
                Identifier.fromNamespaceAndPath(InvarpaintMod.MODID, "resourcepacks/vanilla-cit"),
                PackType.CLIENT_RESOURCES,
                Component.literal("Invariable Paintings CIT"),
                defaultEnabledSource(),
                false,
                Pack.Position.TOP
            );
        }
    }

    /** Equivalente NeoForge di PackActivationType.DEFAULT_ENABLED. */
    private static PackSource defaultEnabledSource() {
        return new PackSource() {
            @Override
            public Component decorate(Component component) {
                return Component.translatable("pack.nameAndSource", component,
                    Component.translatable("pack.source.builtin"));
            }

            @Override
            public boolean shouldAddAutomatically() {
                return true;
            }
        };
    }
}
