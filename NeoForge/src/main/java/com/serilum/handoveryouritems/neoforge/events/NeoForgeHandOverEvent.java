package com.serilum.handoveryouritems.neoforge.events;

import com.serilum.handoveryouritems.events.HandOverEvent;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class NeoForgeHandOverEvent {
	@SubscribeEvent
	public static void onPlayerClick(PlayerInteractEvent.EntityInteract e) {
		InteractionResult result = HandOverEvent.onPlayerClick(e.getEntity(), e.getLevel(), e.getHand(), e.getTarget(), null);
		if (!result.equals(InteractionResult.PASS)) {
			e.setCanceled(true);
			e.setCancellationResult(result);
		}
	}
}
