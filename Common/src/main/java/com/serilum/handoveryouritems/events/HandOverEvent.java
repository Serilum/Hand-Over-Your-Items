package com.serilum.handoveryouritems.events;

import com.serilum.collective.functions.ItemFunctions;
import com.serilum.collective.functions.MessageFunctions;
import com.serilum.handoveryouritems.config.ConfigHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class HandOverEvent {
	public static InteractionResult onPlayerClick(Player player, Level level, InteractionHand hand, Entity target, EntityHitResult hitResult) {
		if (!hand.equals(InteractionHand.MAIN_HAND)) {
			return InteractionResult.PASS;
		}
		
		if (!(target instanceof Player)) {
			return InteractionResult.PASS;
		}
		
		ItemStack stackToGive = player.getItemInHand(hand);
		if (stackToGive.isEmpty()) {
			return InteractionResult.PASS;
		}

		if (ConfigHandler.mustCrouchToGiveItem) {
			if (!player.isCrouching()) {
				return InteractionResult.PASS;
			}
		}

		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}

		int stackSize = stackToGive.getCount();
		String itemString = ItemFunctions.itemToReadableString(stackToGive.getItem());

		Player targetPlayer = (Player)target;
		ItemFunctions.giveOrDropItemStack(targetPlayer, stackToGive.copy());
		stackToGive.setCount(0);

		if (ConfigHandler.sendItemReceivedMessage) {
			MessageFunctions.sendTranslatableMessage(targetPlayer, "collective.handoveryouritems.message.givenby", ChatFormatting.DARK_GREEN, stackSize, itemString, player.getName().getString());
		}

		if (ConfigHandler.sendItemGivenMessage) {
			MessageFunctions.sendTranslatableMessage(player, "collective.handoveryouritems.message.given", ChatFormatting.BLUE, stackSize, itemString, target.getName().getString());
		}

		player.getInventory().setChanged();
		targetPlayer.getInventory().setChanged();

		return InteractionResult.FAIL;
	}
}
