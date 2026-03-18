package com.models;

import com.lists.Pokemons;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Player {
    protected ArrayList<Pokemon> pokemonTeam;
    protected Pokemon actualPokemon;

    public Player() {
        pokemonTeam = new ArrayList<Pokemon>();
    }

    public Pokemon getActualPokemon() {
        return actualPokemon;
    }
    public void setActualPokemon(Pokemon actualPokemon) {
        this.actualPokemon = actualPokemon;
    }

    public ArrayList<Pokemon> getPokemonTeam() {
        return pokemonTeam;
    }

    public void addPokemon(Pokemon pokemon) {
        if (pokemonTeam.size() < 6) {
            pokemonTeam.add(pokemon);
        }
    }
    public void delPokemon(Pokemon pokemon) {
        for(int i = 0; i < pokemonTeam.size(); i++) {
            if (pokemonTeam.get(i) == pokemon) {
                pokemonTeam.remove(i);
                return;
            }
        }
    }

    public void attack(RoundPlayerData attackerData, RoundHistory history) {
        Move actualMove = attackerData.getUsedMove();
        Pokemon attackerPokemon = attackerData.getActualPokemon();
        Pokemon defenderPokemon = attackerData.getTarget().getActualPokemon();
        float multiplier = -1;
        int damage = 0;

        if (actualMove.getAccuracy() >= (int)(Math.random() * 100)) {
            actualMove.getEffect().onRound(attackerData, history);
            multiplier = multiplierCalculator(
                    actualMove.getType().getName(),
                    defenderPokemon.getTypes()
            );

            damage = damageSelect(
                    actualMove,
                    attackerPokemon,
                    defenderPokemon,
                    multiplier
            );

            defenderPokemon.takeDamage(damage);

            actualMove.removePP();
        }

        fillHistory(
                history,
                actualMove.getName(),
                attackerPokemon.getName(),
                multiplier,
                damage
        );
    }

    private int damageSelect(
            Move move,
            Pokemon attackerPokemon,
            Pokemon defenderPokemon,
            float multiplier
    ) {
        switch (move.getSpecialType()) {
            case "physical": {
                return damageCalculator(
                        move,
                        attackerPokemon.getAttack(),
                        defenderPokemon.getDefense(),
                        multiplier
                );
            }
            case "special": {
                return damageCalculator(
                        move,
                        attackerPokemon.getSpecialAttack(),
                        defenderPokemon.getSpecialDefense(),
                        multiplier
                );
            }
        }

        return 0;
    }
    private int damageCalculator(
            Move move,
            int attack,
            int enemyDefence,
            float multiplier
    ) {
        Random random = new Random();

        return  (int)(move.getPower() *
                ((float) attack / enemyDefence) *
                multiplier *
                random.nextFloat(0.85F, 1));
    }
    private float multiplierCalculator(
            String moveTypeName,
            ArrayList<Type> enemyTypes
    ) {
        float multiplier = 1;

        for (Type enemyType : enemyTypes) {
            for (String weaknessEnemyTypeName : enemyType.getWeakness()) {
                if (Objects.equals(
                        moveTypeName, weaknessEnemyTypeName.toLowerCase()
                )) {
                    multiplier *= 2;
                }
            }

            for (String resistanceEnemyTypeName : enemyType.getResistance()) {
                if (Objects.equals(
                        moveTypeName, resistanceEnemyTypeName.toLowerCase()
                )) {
                    multiplier *= 0.5F;
                }
            }

            for (String immuneEnemyTypeName : enemyType.getImmune()) {
                if (Objects.equals(
                        moveTypeName, immuneEnemyTypeName.toLowerCase())
                ) {
                    multiplier *= 0;
                }
            }
        }

        return multiplier;
    }

    public void randomTeam(Pokemons pokemons) {
        Random random = new Random();
        pokemonTeam = pokemons.randomList(random.nextInt(3, 7));
    }

    public void fillHistory(
            RoundHistory history,
            String moveName,
            String pokemonName,
            float multiplier,
            int damage
    ) {
        history.addHistory(pokemonName + " utilise " + moveName);
        System.out.println(pokemonName + " / " + moveName + " / " + multiplier);

        if (multiplier == -1) {
            history.addHistory("Loupé, skill issue xD");
        } else {
            if (multiplier >= 3) {
                history.addHistory("Super efficace !");
            } else if (multiplier >= 1.5) {
                history.addHistory("Efficace !");
            } else if (multiplier < 0.5) {
                history.addHistory("Super peu efficace !");
            } else if (multiplier < 1) {
                history.addHistory("Peu efficace !");
            }
        }

        history.addHistory("Dégats : " + damage);
    }
}
