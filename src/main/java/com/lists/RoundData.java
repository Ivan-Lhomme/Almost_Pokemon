package com.lists;

import com.models.Pokemon;
import com.models.RoundPlayerData;
import java.util.ArrayList;

public class RoundData {
    private final ArrayList<RoundPlayerData> list;

    public RoundData(
            RoundPlayerData player1, RoundPlayerData player2
    ) {
        this.list = new ArrayList<>();

        if (player1.getActualPokemon().getSpeed()
                >= player2.getActualPokemon().getSpeed()) {
            if (player1.getUsedMove() != null) list.add(player1);
            if (player2.getUsedMove() != null) list.add(player2);
        } else {
            if (player2.getUsedMove() != null) list.add(player2);
            if (player1.getUsedMove() != null) list.add(player1);
        }
    }

    public ArrayList<RoundPlayerData> getList() {
        return list;
    }

    public void removeByPokemon(Pokemon pokemon) {
        if (list.getFirst().getActualPokemon() == pokemon) {
            list.removeFirst();
        } else {
            list.removeLast();
        }
    }
}
