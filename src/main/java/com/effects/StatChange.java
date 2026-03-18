package com.effects;

import com.lists.RoundData;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

public class StatChange implements IEffect {
    private final String target;
    private final String setName;
    private final int amount;

    public StatChange(String target, String setName, int amount) {
        this.target = target.toLowerCase();
        this.setName = setName.toLowerCase();
        this.amount = amount;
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

    public void applyStatChange(
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    ) {
        Pokemon actualTarget = target.equals("self") ? attacker : defender;
        actualTarget.modifyStatStage(setName, amount);
        String direction = amount > 0 ? "augmente" : "baisse";
        history.addHistory(
                "=> La statistique "
                + setName + " de " + actualTarget.getName()
                + " " + direction + " !");
    }
}