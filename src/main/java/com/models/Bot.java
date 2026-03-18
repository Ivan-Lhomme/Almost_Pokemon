package com.models;

import com.lists.Moves;

import java.util.Random;

public class Bot extends Player {
    public Move makeAction() {
        if (Math.random() > 0.33) {
            return makeMove();
        }

        return makeSwitch();
    }

    private Move makeMove() {
        Random random = new Random();

        Moves actualPokemonMoves = actualPokemon.getSelectedMoves();
        return actualPokemonMoves.findByIndex(
                random.nextInt(actualPokemonMoves.size())
        );
    }
    private Move makeSwitch() {
        Random random = new Random();
        Pokemon newPokemon;

        do {
            newPokemon = pokemonTeam.get(random.nextInt(pokemonTeam.size()));
        } while (newPokemon == actualPokemon);

        actualPokemon = newPokemon;
        return new Move();
    }
}
