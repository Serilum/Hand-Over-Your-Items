package com.serilum.handoveryouritems.forge.events;

import com.serilum.handoveryouritems.events.HandOverEvent;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

public class ForgeHandOverEvent {
	public static void registerEventsInBus() {
		// BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeHandOverEvent.class);

		PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(ForgeHandOverEvent::onPlayerClick);
	}

	@SubscribeEvent
	public static boolean onPlayerClick(PlayerInteractEvent.EntityInteractSpecific e) {
		InteractionResult result = HandOverEvent.onPlayerClick(e.getEntity(), e.getLevel(), e.getHand(), e.getTarget(), null);
		if (result.equals(InteractionResult.PASS)) {
			return false;
		}

		e.setCancellationResult(result);
		return true;
	}
}
