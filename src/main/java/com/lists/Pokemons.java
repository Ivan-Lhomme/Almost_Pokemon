package com.lists;

import com.DB;
import com.models.Pokemon;
import com.models.Type;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Pokemons {
    private HashMap<String, Pokemon> list;
    private ArrayList<Pokemon> listSort;

    public Pokemons(Types typesList, Moves movesList) {
        DB db = new DB();
        list = new HashMap<>();
        listSort = new ArrayList<>();

        try {
            for (Map<String, Object> pokemonData : db.getPokemonsData()) {
                String pokemonName = (String) pokemonData.get("name");

                ArrayList<Type> pokemonTypes = new ArrayList<>();
                for (String typeName : db.getTypesFromPokemon(pokemonName)) {
                    Type type = typesList.findByName(typeName);
                    if (type != null) {
                        pokemonTypes.add(type);
                    }
                }

                Moves pokemonMoves = new Moves();
                for (String moveName : db.getMovesFromPokemon(pokemonName)) {
                    pokemonMoves.addMove(movesList.findByName(moveName));
                }

                Pokemon actualPokemon = new Pokemon(
                        pokemonName,
                        (int) pokemonData.get("hp"),
                        (int) pokemonData.get("attack"),
                        (int) pokemonData.get("specialAttack"),
                        (int) pokemonData.get("defense"),
                        (int) pokemonData.get("specialDefense"),
                        (int) pokemonData.get("speed"),
                        pokemonTypes,
                        pokemonMoves
                );
                try {
                    actualPokemon.getSelectedMoves().addMove(pokemonMoves.getFirst());
                } catch (Exception _) {}

                list.put(pokemonName.toLowerCase(), actualPokemon);
                listSort.add(actualPokemon);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        db.close();
    }

    public ArrayList<Pokemon> getListSort() {
        return listSort;
    }

    public Pokemon findByName(String name) {
        return list.get(name.toLowerCase());
    }

    public ArrayList<Pokemon> randomList(int pokemonNumber) {
        ArrayList<Pokemon> randomPokemonList = new ArrayList<>();

        for(int i = 0; i < pokemonNumber; i++) {
            Random random = new Random();
            Pokemon randomPokemon;

            do {
                randomPokemon = listSort.get(
                        random.nextInt(listSort.size())
                ).copy();
            } while (randomPokemon.getMoves().size() == 0);

            randomPokemon.selecteRandomMoves();

            randomPokemonList.add(randomPokemon);
        }

        return randomPokemonList;
    }
}