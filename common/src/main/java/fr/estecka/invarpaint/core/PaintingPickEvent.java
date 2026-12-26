package fr.estecka.invarpaint.core;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.painting.Painting;
import net.minecraft.world.item.ItemStack;
import fr.estecka.invarpaint.api.PaintStackUtil;

/**
 * Pick con Ctrl su un quadro: restituisce l'item con la variante bloccata.
 * Su Fabric lo chiama PlayerPickItemEvents, su NeoForge un mixin dedicato.
 */
public class PaintingPickEvent
{
	static public ItemStack onPickItemFromEntity(ServerPlayer player, Entity entity, boolean requestIncludeData){
		if (requestIncludeData && entity instanceof Painting)
			return PaintStackUtil.CreateVariant(entity);
		else
			return null;
	}
}
