package com.effects;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;
import com.status.*;

import java.util.Random;

public class ApplyStatu implements IEffect {
    private final String statuName;
    private final int chance;

    public ApplyStatu(String statuName, int chance) {
        this.statuName = statuName.toLowerCase();
        this.chance = chance;
    }

    @Override
    public void onStartRound(
            RoundData roundData,
            Pokemon attacker,  Pokemon defender,
            RoundHistory history
    ) {
    }

    @Override
    public void onRound(RoundPlayerData attacker, RoundHistory history) {}

    @Override
    public void onEndRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        Random random = new Random();

        if (random.nextInt(100) < chance) {
            if (defender.getStatuEffect() instanceof NoEffect) {
                StatuEffect newStatus = null;
                switch (statuName) {
                    case "burn":
                        newStatus = new Burn(defender);
                        break;
                    case "freeze":
                        newStatus = new Freeze();
                        break;
                    case "paralyze":
                        newStatus = new Paralyze(defender);
                        break;
                    case "poison":
                        newStatus = new Poison();
                        break;
                }

                if (newStatus != null) {
                    defender.setStatuEffect(newStatus);
                    System.out.println(
                            defender.getName() +
                                    " est maintenant affecté par : " +
                                    statuName +
                                    " !");
                }
            }
        }
    }
}