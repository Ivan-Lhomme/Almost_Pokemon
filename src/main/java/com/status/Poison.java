package com.status;

import com.lists.RoundData;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

public class Poison extends StatuEffect {
    public Poison() {
        super("poison");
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
        attacker.takeDamage(attacker.getMaxHp() / 8);
    }
}
