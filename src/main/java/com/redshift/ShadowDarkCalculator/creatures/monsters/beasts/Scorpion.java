package com.redshift.ShadowDarkCalculator.creatures.monsters.beasts;

import com.redshift.ShadowDarkCalculator.actions.DamageType;
import com.redshift.ShadowDarkCalculator.actions.weapons.Weapon;
import com.redshift.ShadowDarkCalculator.creatures.Creature;
import com.redshift.ShadowDarkCalculator.creatures.CreatureLabel;
import com.redshift.ShadowDarkCalculator.creatures.Stats;
import com.redshift.ShadowDarkCalculator.creatures.monsters.Monster;
import com.redshift.ShadowDarkCalculator.dice.RollModifier;
import lombok.extern.slf4j.Slf4j;

import static com.redshift.ShadowDarkCalculator.dice.DifficultyClass.EASY;
import static com.redshift.ShadowDarkCalculator.dice.SingleDie.*;

/**
 * Desert-dwelling arachnids with pincers and curved tail stingers.
 * AC 11, HP 1, ATK 1 sting +1 (1 + poison), MV near (climb)
 * S -4, D +1, C +0, I -4, W +0, Ch -4, AL N, LV 0
 * Poison. DC 9 CON or go to 0 HP.
 */

@Slf4j
public class Scorpion extends Monster {

    public Scorpion(String name) {
        super(
                name,
                0,
                new Stats(3,12,3,3,10,3),
                13,
                1,
                new Stinger()
            );
        getLabels().add(CreatureLabel.CHAOTIC);
    }

    private static class Stinger extends Weapon {

        private Stinger() {
            super("Sting", D1, RollModifier.DEXTERITY);
            addPiercing();
        }

        @Override
        protected boolean performSingleTargetAttack(Creature actor, Creature target) {
            final boolean attackHits = super.performSingleTargetAttack(actor, target);

            if (attackHits) {
                if (target.getCurrentHitPoints() != 0) {
                    if (target.getStats().constitutionSave(EASY.getDc())) {
                        log.info("{} resists the effects of poison.", target.getName());
                    } else {
                        log.info("{} is poisoned and falls over.", target.getName());
                        target.takeDamage(target.getCurrentHitPoints(), new DamageType().addPoison().addPiercing());
                    }
                }
            }

            return attackHits;
        }
    }
}
