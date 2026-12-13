package com.serilum.dismountentity.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.player.Player;

public class Util {
	public static boolean isLeashedTo(Entity target, Player player) {
		if (!(target instanceof Leashable leashable)) {
			return false;
		}

		return leashable.getLeashHolder() == player;
	}
}
