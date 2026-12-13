package com.serilum.dismountentity.events;

import com.serilum.dismountentity.config.ConfigHandler;
import com.serilum.dismountentity.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

import java.util.List;

public class DismountEvent {
	public static InteractionResult onPlayerInteract(Player player, Level level, InteractionHand hand, Entity target, EntityHitResult hitResult) {
		if (level.isClientSide()) {
			return InteractionResult.PASS;
		}

		if (!player.isCrouching()) {
			return InteractionResult.PASS;
		}

		if (Util.isLeashedTo(target, player)) {
			return InteractionResult.PASS;
		}

		boolean dismountedAnyone = false;
		List<Entity> mounted = target.getPassengers();

		for (Entity entity : mounted) {
			if (entity instanceof Player && !ConfigHandler.beAbleToDismountOtherPlayers) {
				continue;
			}

			entity.stopRiding();
			dismountedAnyone = true;
		}

		if (dismountedAnyone) {
			return InteractionResult.SUCCESS;
		}

		return InteractionResult.PASS;
	}
}