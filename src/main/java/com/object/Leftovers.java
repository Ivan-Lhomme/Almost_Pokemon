package com.object;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

public class Leftovers implements IEffect {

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
    ) {
        if (attacker.getHp() > 0 && attacker.getHp() < attacker.getMaxHp()) {
            int healAmount = Math.max(1, attacker.getMaxHp() / 16);
            attacker.heal(healAmount);
            history.addHistory(
                    attacker.getName()
                    + " restaure ses PV grâce à ses Restes !");
        }
    }
}