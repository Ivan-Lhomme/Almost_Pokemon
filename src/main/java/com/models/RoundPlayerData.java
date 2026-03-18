package com.models;

public class RoundPlayerData {
    Player player;
    Pokemon actualPokemon;
    Move usedMove;
    Player target;

    public RoundPlayerData(
            Player player, Pokemon actualPokemon,
            Move usedMove, Player target
    ) {
        this.player = player;
        this.actualPokemon = actualPokemon;
        this.usedMove = usedMove;
        this.target = target;
    }

    public Player getPlayer() {
        return player;
    }
    public Pokemon getActualPokemon() {
        return actualPokemon;
    }
    public Move getUsedMove() {
        return usedMove;
    }
    public Player getTarget() {
        return target;
    }
}
