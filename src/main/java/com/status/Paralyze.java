package com.status;

import com.lists.RoundData;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

public class Paralyze extends StatuEffect {
    public Paralyze(Pokemon target) {
        super("paralyse");

        target.setSpeed(target.getSpeed() / 2);
    }

    @Override
    public void onStartRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        if (Math.random() <= 0.25) {
            roundData.removeByPokemon(attacker);
        }
    }

    @Override
    public void onRound(RoundPlayerData attacker, RoundHistory history) {}
    @Override
    public void onEndRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {}
}
