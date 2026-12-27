package tk.estecka.invarpaint.stockbook;

import java.util.function.Consumer;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

public class StockbookItem
extends Item
{
	static public final Identifier ID = Identifier.fromNamespaceAndPath("invarpaint", "stockbook");
	// Registrato dalla glue del loader all'avvio, prima di ogni uso.
	static public Item ITEM;

	/**
	 * Libro completo per la tab creativa, o null se il registro quadri
	 * non e disponibile. L'inserimento nella tab lo fa la glue del loader,
	 * come prima: Stockbook dopo il libro scrivibile, completo dopo di lui.
	 */
	static public ItemStack CreateCompleteBook(net.minecraft.core.HolderLookup.Provider holders){
		final var registry = holders.lookup(Registries.PAINTING_VARIANT);
		if (!registry.isPresent())
			return null;

		ItemStack fullBook = new ItemStack(ITEM);

		Object2IntMap<PaintingEntry> everything = new Object2IntOpenHashMap<>();
		for (Holder<PaintingVariant> entry : registry.get().listElements().toList())
			everything.put(new PaintingEntry(entry), 1);

		fullBook.set(VariantCollectionComponent.TYPE, new VariantCollectionComponent(everything));
		fullBook.set(DataComponents.ITEM_NAME, Component.translatable("item.invarpaint.stockbook.name.complete"));
		fullBook.set(DataComponents.RARITY, Rarity.EPIC);
		fullBook.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		return fullBook;
	}


	public StockbookItem(Item.Properties settings){
		super(settings);
	}

	@Override
	public InteractionResult use(Level world, Player player, InteractionHand hand){
		ItemStack stack = player.getItemInHand(hand);

		// Check might superfluous, especially if stockboocks are to become dyable.
		if (stack.is(ITEM)){
			player.playSound(SoundEvents.BOOK_PAGE_TURN, 1.0F, 1.0F);
			player.openMenu(StockbookServerHandler.GetFactory(stack));
			return InteractionResult.SUCCESS;
		}
		else
			return InteractionResult.FAIL;
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay displayComponent, Consumer<Component> tooltip, TooltipFlag type){
		VariantCollectionComponent component = stack.get(VariantCollectionComponent.TYPE);
		if (component == null || component.content.isEmpty() || !displayComponent.shows(VariantCollectionComponent.TYPE))
			return;

		int stored=0, found=0;
		for (var entry : component.content.entrySet()){
			++found;
			stored += (entry.getValue() > 0) ? 1 : 0;
		}

		tooltip.accept(Component.translatable("item.invarpaint.stockbook.tooltip.content", stored, found).withStyle(ChatFormatting.GRAY));
	}
}
