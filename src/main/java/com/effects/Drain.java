package com.effects;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

public class Drain implements IEffect {
    private int percentage;

    public Drain(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public void onStartRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {}

    @Override
    public void onRound(RoundPlayerData attacker, RoundHistory history) {}

    @Override
    public void onEndRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {}

    public void applyDrain(
            Pokemon attacker, int damageDealt,
            RoundHistory history
    ) {
        int healAmount = (int) (damageDealt * (percentage / 100.0f));

        if (healAmount > 0) {
            attacker.heal(healAmount);
            history.addHistory(
                    attacker.getName()
                    + " aspire l'énergie et récupère "
                    + healAmount + " PV !");
        }
    }
}