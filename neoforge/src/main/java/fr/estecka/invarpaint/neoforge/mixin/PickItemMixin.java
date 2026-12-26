package fr.estecka.invarpaint.neoforge.mixin;

import fr.estecka.invarpaint.core.PaintingPickEvent;
import net.minecraft.network.protocol.game.ServerboundPickItemFromEntityPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Equivalente NeoForge di PlayerPickItemEvents.ENTITY (Fabric):
 * se il pick con Ctrl riguarda un quadro, lo stack diventa quello
 * con la variante bloccata, come nell'originale.
 */
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class PickItemMixin {
    @Shadow
    public ServerPlayer player;

    @ModifyVariable(
        method = "handlePickItemFromEntity",
        at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/world/entity/Entity;getPickResult()Lnet/minecraft/world/item/ItemStack;"),
        ordinal = 0
    )
    private ItemStack invarpaint$pickPaintingVariant(ItemStack original, ServerboundPickItemFromEntityPacket packet) {
        Entity entity = player.level().getEntityOrPart(packet.id());
        ItemStack picked = PaintingPickEvent.onPickItemFromEntity(player, entity, packet.includeData());
        return picked != null ? picked : original;
    }
}
