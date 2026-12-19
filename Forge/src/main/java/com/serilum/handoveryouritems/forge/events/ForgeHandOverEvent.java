package com.serilum.handoveryouritems.forge.events;

import com.serilum.handoveryouritems.events.HandOverEvent;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeHandOverEvent {
	@SubscribeEvent
	public static void onPlayerClick(PlayerInteractEvent.EntityInteract e) {
		InteractionResult result = HandOverEvent.onPlayerClick(e.getEntity(), e.getLevel(), e.getHand(), e.getTarget(), null);
		if (!result.equals(InteractionResult.PASS)) {
			e.setCanceled(true);
			e.setCancellationResult(result);
			e.setResult(Result.DENY);
		}
	}
}
