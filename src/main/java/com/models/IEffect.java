package com.models;

import com.lists.RoundData;

public interface IEffect {
    void onStartRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    );
    void onRound(RoundPlayerData attacker, RoundHistory history);
    void onEndRound(
            RoundData roundData,
            Pokemon attacker, Pokemon defender,
            RoundHistory history
    );
}
