package com.object;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;
import java.util.Random;


public class Quick_Claw implements IEffect {

    @Override
    public void onStartRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        Random random = new Random();
        if (random.nextInt(100) < 20) {
            if (roundData.getList().get(1).getActualPokemon() == attacker) {
                RoundPlayerData p1 = roundData.getList().get(0);
                RoundPlayerData p2 = roundData.getList().get(1);

                roundData.getList().set(0, p2);
                roundData.getList().set(1, p1);

                history.addHistory(
                        "La Vive Griffe de "
                        + attacker.getName()
                        + " lui permet d'attaquer en premier !");
            }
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