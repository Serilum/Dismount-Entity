package com.serilum.dismountentity.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public class Util {
	public static boolean isLeashedTo(Entity target, Player player) {
		if (!(target instanceof Mob mob)) {
			return false;
		}

		return mob.getLeashHolder() == player;
	}
}
