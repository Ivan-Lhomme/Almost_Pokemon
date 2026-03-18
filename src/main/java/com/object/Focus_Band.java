package com.object;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;
import java.util.Random;

public class Focus_Band implements IEffect {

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
        if (attacker.getHp() == 0) {
            Random random = new Random();
            if (random.nextInt(100) < 10) {
                attacker.heal(1);
                history.addHistory(
                        "Le Bandeau de "
                        + attacker.getName()
                        + " lui permet de tenir le coup de justesse !");
            }
        }
    }
}