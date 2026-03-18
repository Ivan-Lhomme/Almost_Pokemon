package com.status;

import com.lists.RoundData;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

import java.util.ArrayList;

public class Burn extends StatuEffect {
    public Burn(Pokemon target) {
        super("burn");

        target.setAttack(target.getAttack() / 2);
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
    ) {
        attacker.takeDamage(attacker.getMaxHp() / 16);
    }
}
