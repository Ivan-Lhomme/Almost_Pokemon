package com.lists;

import com.DB;
import com.models.IEffect;
import com.models.Pokemon;
import com.models.RoundHistory;
import com.models.RoundPlayerData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class pokemonItems {

    private final HashMap<String, pokemonItems> list;
    private final ArrayList<pokemonItems> listSort;

    public pokemonItems(String objetName, String description, IEffect effetObjet) {
        DB db = new DB();
        list = new HashMap<>();
        listSort = new ArrayList<>();

        for (Map<String, Object> objetData : db.getObjetsData()) {
            objetName = (String) objetData.get("name");
            effetObjet = assignerEffet(objetName);

            pokemonItems nouvelObjet = new pokemonItems(
                    objetName,
                    (String) objetData.get("description"),
                    effetObjet
            );

            list.put(objetName, nouvelObjet);
            listSort.add(nouvelObjet);
        }

        db.close();
    }

    public ArrayList<pokemonItems> getObjets() {
        return listSort;
    }

    public pokemonItems findByName(String name) {
        return list.get(name);
    }

    private IEffect assignerEffet(String objetName) {
        switch (objetName) {
            case "Heal":
                return effetHeal;
            case "BoostStat":
                return effetBoostStat;
            case "BloqueStatut":
                return effetBloqueStatut;
            case "BoostMove":
                return effetBoostMove;
            default:
                return effetAucun;
        }


    }

    private static final IEffect effetHeal = new IEffect() {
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
            history.addHistory(
                    attacker.getName()
                    + " se soigne un peu grâce à son objet !");
        }
    };

    private static final IEffect effetBoostStat = new IEffect() {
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
    };

    private static final IEffect effetBloqueStatut = new IEffect() {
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
    };

    private static final IEffect effetBoostMove = new IEffect() {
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
    };

    private static final IEffect effetAucun = new IEffect() {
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
    };
}