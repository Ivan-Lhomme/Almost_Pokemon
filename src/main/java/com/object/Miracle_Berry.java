package com.object;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;
import com.status.NoEffect;

public class Miracle_Berry implements IEffect {
    private boolean isConsumed = false;

    @Override
    public void onStartRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        checkAndCure(attacker, history);
    }

    @Override
    public void onRound(RoundPlayerData attacker, RoundHistory history) {}

    @Override
    public void onEndRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        checkAndCure(attacker, history);
    }

    private void checkAndCure(Pokemon pokemon, RoundHistory history) {
        if (!isConsumed && !(pokemon.getStatuEffect() instanceof NoEffect)) {
            pokemon.removeEffect();
            isConsumed = true;
            history.addHistory(
                    pokemon.getName()
                    + " mange sa Baie Miracle"
                    + "et guérit de son statut !");
        }
    }
}