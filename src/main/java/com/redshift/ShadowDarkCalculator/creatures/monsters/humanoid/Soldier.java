package com.redshift.ShadowDarkCalculator.creatures.monsters.humanoid;

import com.redshift.ShadowDarkCalculator.actions.PerformAllActions;
import com.redshift.ShadowDarkCalculator.actions.PerformOneAction;
import com.redshift.ShadowDarkCalculator.actions.weapons.WeaponBuilder;
import com.redshift.ShadowDarkCalculator.creatures.CreatureLabel;
import com.redshift.ShadowDarkCalculator.creatures.Stats;
import com.redshift.ShadowDarkCalculator.creatures.monsters.Monster;

import static com.redshift.ShadowDarkCalculator.dice.SingleDie.D8;

/**
 * An armed foot soldier trained in the ways of battlefield combat.
 * AC 15 (chainmail + shield), HP 10
 * ATK 1 longsword +2 (1d8) or 1 crossbow (far) +1 (1d6), MV near
 * S +1, D +0, C +1, I +0, W +0, Ch +0, AL L, LV 2
 */

public class Soldier extends Monster {

    public Soldier(String name) {
        super(
                name,
                2,
                new Stats(12, 10, 12, 10,10, 10),
                15,
                D8.roll() + D8.roll() + 1,
                new PerformOneAction(
                        WeaponBuilder.LONGSWORD.build().addAttackRollBonus(1),
                        WeaponBuilder.CROSSBOW.build().addAttackRollBonus(1)

                )
        );
        getLabels().add(CreatureLabel.FRONT_LINE);
        getLabels().add(CreatureLabel.HUMANOID);
        getLabels().add(CreatureLabel.LAWFUL);
    }

}
