package com.lists;

import com.DB;
import com.models.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Moves {
    private final HashMap<String, Move> list;
    private final ArrayList<Move> listSort;

    public Moves() {
        list = new HashMap<>();
        listSort = new ArrayList<>();
    }
    public Moves(Moves moves) {
        list = new HashMap<>(moves.getList());
        listSort = new ArrayList<>(moves.getMoves());
    }
    public Moves(Types types) {
        DB db = new DB();
        list = new HashMap<>();
        listSort = new ArrayList<>();

        try {
            for (Map<String, Object> move : db.getMovesData()) {
                Move newMove = new Move(
                    (String)move.get("name"),
                    (int)move.get("power"),
                    (int)move.get("accuracy"),
                    (int)move.get("powerPoint"),
                    types.findByName((String)move.get("typeName")),
                    (String)move.get("specialTypeName"),
                    Moves.moveEffects[0]
                );

                list.put((String)move.get("name"), newMove);
                listSort.add(newMove);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        db.close();
    }

    public HashMap<String, Move> getList() {
        return list;
    }
    public ArrayList<Move> getMoves() {
        return listSort;
    }
    public Move getFirst() {
        return listSort.getFirst();
    }
    public Move findByName(String name) {
        return list.get(name);
    }
    public Move findByIndex(int index) {
        try {
            return listSort.get(index);
        } catch (Exception e) {
            return null;
        }
    }
    public int size() {
        return list.size();
    }

    public void swapMove(Move oldMove, Move newMove) {
        if (oldMove != null && list.containsValue(oldMove)) {
            for (int i = 0; i < listSort.size(); i++) {
                if (listSort.get(i) == oldMove) {
                    listSort.remove(i);
                    list.remove(oldMove.getName());

                    listSort.add(newMove);
                    list.put(newMove.getName(), newMove);
                    return;
                }
            }
        }

        addMove(newMove);
    }
    public void addMove(Move move) {
        if (!list.containsValue(move)) {
            list.put(move.getName(), move);
            listSort.add(move);
        }
    }
    public boolean contain(Move selectedMove) {
        return list.get(selectedMove.getName()) != null;
    };
    public Moves copy() {
        return new Moves(this);
    }

    static IEffect[] moveEffects = {
            new IEffect() {
                @Override
                public void onStartRound(
                        RoundData roundData,
                        Pokemon attacker, Pokemon defender,
                        RoundHistory history
                ) {}

                @Override
                public void onRound(
                        RoundPlayerData attacker, RoundHistory history
                ) {}

                @Override
                public void onEndRound(
                        RoundData roundData,
                        Pokemon attacker, Pokemon defender,
                        RoundHistory history
                ) {}
            }
    };
}
