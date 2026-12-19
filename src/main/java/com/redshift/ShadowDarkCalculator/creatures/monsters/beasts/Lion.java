package com.redshift.ShadowDarkCalculator.creatures.monsters.beasts;

import com.redshift.ShadowDarkCalculator.actions.PerformAllActions;
import com.redshift.ShadowDarkCalculator.actions.weapons.Weapon;
import com.redshift.ShadowDarkCalculator.creatures.CreatureLabel;
import com.redshift.ShadowDarkCalculator.creatures.Stats;
import com.redshift.ShadowDarkCalculator.creatures.monsters.Monster;
import com.redshift.ShadowDarkCalculator.dice.RollModifier;

import static com.redshift.ShadowDarkCalculator.dice.SingleDie.D8;

/**
 * Tawny great cats that hunt in open plains. Males have manes.
 * AC 12, HP 15, ATK 2 rend +4 (1d8), MV near
 * S +4, D +2, C +2, I -3, W +1, Ch -3, AL N, LV 3
 */

public class Lion extends Monster {

    public Lion(String name) {
        super(
                name,
                3,
                new Stats(18,14,14,6,12,6),
                12,
                D8.roll() + D8.roll() + + D8.roll() + 2,
                new PerformAllActions(
                        new Weapon("Rend", D8, RollModifier.STRENGTH).addPiercing(),
                        new Weapon("Rend", D8, RollModifier.STRENGTH).addPiercing()
                )
        );
        getLabels().add(CreatureLabel.NEUTRAL);
    }

}
