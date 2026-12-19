package com.redshift.ShadowDarkCalculator.creatures.monsters.monstrosities;

import com.redshift.ShadowDarkCalculator.actions.DamageType;
import com.redshift.ShadowDarkCalculator.actions.weapons.Weapon;
import com.redshift.ShadowDarkCalculator.creatures.Creature;
import com.redshift.ShadowDarkCalculator.creatures.CreatureLabel;
import com.redshift.ShadowDarkCalculator.creatures.Stats;
import com.redshift.ShadowDarkCalculator.creatures.monsters.Monster;
import com.redshift.ShadowDarkCalculator.dice.RollModifier;
import com.redshift.ShadowDarkCalculator.encounter.Encounter;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static com.redshift.ShadowDarkCalculator.dice.SingleDie.*;

/**
 * A towering, amphibious reptile with a bouquet of snake heads writhing on long necks.
 * AC 15, HP *, ATK 1 bite (near) +6 (1d8), MV near (swim)
 * S +5, D +1, C +2, I -2, W +1, Ch -2, AL N, LV * Heads.
 * Choose how many heads the hydra has. Each is LV 2, AC 15, HP 11, and can make 1 bite
 * attack. A killed head sprouts into two new heads at the start of the hydra's turn
 * unless cauterized beforehand. The hydra's LV is all the heads combined.
 */

@Slf4j
public class Hydra extends Monster {

    public Hydra(String name) {
        this(name, 5);
    }

    public Hydra(String name, int heads) {
        super(
                name,
                heads * 2, // Heads are 2 LV each
                new Stats(20,12,14,6,12,6),
                15,
                heads * 11,
                new HydraHeads(heads)
        );
        getLabels().add(CreatureLabel.FRONT_LINE);
        getLabels().add(CreatureLabel.NEUTRAL);
    }

    @Override
    public void takeDamage(int amount, DamageType damageType) {
        super.takeDamage(amount, damageType);

        // Fire or acid will cauterize any dead hydra heads so they don't regrow.

        if (damageType.isAcid() || damageType.isFire()) {
            HydraHeads hydraHeads = (HydraHeads) this.getAction();
            hydraHeads.cauterizeHeads(this);
        }
    }


    /**
     * Represents the hydra's heads.
     */

    @Getter
    private static class HydraHeads extends Weapon {

        private int maximumNumberOfHeads;

        private HydraHeads(int numberOfHeads) {
            super("Bite", D8, RollModifier.STRENGTH);
            this.maximumNumberOfHeads = numberOfHeads;
        }

        @Override
        public void perform(Creature actor, List<Creature> enemies, List<Creature> allies, Encounter encounter) {

            // Regrow any heads killed but not cauterized
            regrowHeads(actor);

            // Calculate the number of heads to attack

            int heads = calculateHeads(actor);

            log.info("Attacking Heads of {}: {}", actor.getName(), heads);

            // Attacks once for each head

            for (int i = 0; i < heads; i++) {
                final Creature target = actor.getSingleTargetSelector().get(enemies);

                if (target == null) {
                    log.info("{} is skipping their turn... no target!", actor.getName());
                } else {
                    performSingleTargetAttack(actor, target);
                }
            }
        }

        /**
         * Calculates the number of heads remaining based on hit points.
         */

        private int calculateHeads(Creature actor) {
            // When heads are chopped off and cauterized
            BigDecimal currentHitPoints = new BigDecimal(actor.getCurrentHitPoints());
            BigDecimal result = currentHitPoints.divide(new BigDecimal(11), 0, RoundingMode.UP);

            return result.intValue();
        }

        /**
         * Called when fire or acid damage is done to the hydra to cap the number of heads that can regrow.
         */

        private void cauterizeHeads(Creature actor) {
            // Simply set the number of max heads equal to the current number of heads.
            maximumNumberOfHeads = calculateHeads(actor);
        }

        /**
         * Regrow up to 2 heads per head chopped off counting up to the current number of heads total.
         */

        private void regrowHeads(Creature actor) {
            int currentHeads = calculateHeads(actor);

            int headSlotsToRegrow = maximumNumberOfHeads - currentHeads;

            if (headSlotsToRegrow > 0) {
                // Regrow 2 heads per head "slot" to regrow!
                int headsToRegrow = headSlotsToRegrow * 2;

                maximumNumberOfHeads = currentHeads + headsToRegrow;

                log.info("{} regrows {} heads!", actor.getName(), headsToRegrow);
                actor.setMaxHitPoints(maximumNumberOfHeads * 11);
                actor.healDamage(headsToRegrow * 11);
            }
        }
    }

}