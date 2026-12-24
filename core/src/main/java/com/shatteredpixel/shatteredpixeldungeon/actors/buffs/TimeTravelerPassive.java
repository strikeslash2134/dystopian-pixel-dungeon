/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;

public class TimeTravelerPassive extends Buff {
	
	{
		//unlike other buffs, this one acts after the hero and takes priority against other effects
		//healing is much more useful if you get some of it off before taking damage
		actPriority = HERO_PRIO - 1;
		
		type = buffType.POSITIVE;
		
		announced = false;
	}
	
	/* TARGET ==> NULL when ran
	@Override
	public boolean attachTo(Char Target) {
		if(super.attachTo(target)) {
			if (target instanceof Hero && ((Hero)target).heroClass != HeroClass.TIMETRAVELER){
				detach();
				return false;
			}
			return true;
		}
		return false;
	}*/
	
	public void onMove(){
		if (target instanceof Hero) {
			Hero hero = (Hero) target;
			if (hero.isAlive() && hero.HP < hero.HT) {
				hero.HP = Math.min(hero.HP + 1, hero.HT);
				if (hero.sprite != null) {
					hero.sprite.showStatus(CharSprite.POSITIVE, "+1");
				}
			}
		}
	}
	
	@Override
	public int icon() {
		return BuffIndicator.NONE;
	}

	@Override
	public String toString() {
		return "Temporal Regeneration";
	}
	
	@Override
	public String desc() {
		return "The Time Traveler slowly regenerates health 1HP with every step taken.";
	}
}
