package com.effects;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

import java.util.Random;

public class MultiHit implements IEffect {
    private final int minHit;
    private final int maxHit;

    public MultiHit(int minHit, int maxHit) {
        this.minHit = minHit;
        this.maxHit = maxHit;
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

    public int generateNumberOfHits() {
        if (minHit == maxHit) {
            return minHit;
        }

        if (minHit == 2 && maxHit == 5) {
            Random random = new Random();
            int chance = random.nextInt(100);

            if (chance < 35) {
                return 2;
            } else if (chance < 70) {
                return 3;
            } else if (chance < 85) {
                return 4;
            } else {
                return 5;
            }
        }

        Random random = new Random();
        return random.nextInt((maxHit - minHit) + 1) + minHit;
    }
}