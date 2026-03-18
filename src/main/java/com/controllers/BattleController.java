package com.controllers;

import com.lists.RoundData;
import com.models.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

public class BattleController extends AbstractController {
    private Player player1;
    private Bot player2;

    private boolean isPlayer1Dead;
    private boolean isPlayer2Dead;

    @FXML private TextArea battleHistory;

    @FXML private Text player1PokemonName;
    @FXML private Text player1PokemonTypes;
    @FXML private ProgressBar player1HpBar;
    @FXML private Text player1Hp;
    @FXML private HBox movesBox;
    @FXML private HBox player1PokemonsBox;

    @FXML private Text player2PokemonName;
    @FXML private Text player2PokemonTypes;
    @FXML private ProgressBar player2HpBar;
    @FXML private Text player2Hp;
    @FXML private HBox player2PokemonsBox;

    public void attack(Move move) {
        addHistory(game.nextRound(move, player2.makeAction()));

        verifyDead();

        updatePlayer1();
        updatePlayer2();
    }

    @Override
    public void onLoad() {
        isPlayer1Dead = false;
        isPlayer2Dead = false;

        player1 = game.getPlayer();
        player2 = game.getBot();

        player1.setActualPokemon(player1.getPokemonTeam().getFirst());
        player2.setActualPokemon(player2.getPokemonTeam().getFirst());

        updatePlayer1();
        updatePlayer2();
    }

    private void verifyDead() {
        verifyDeadPokemonP1();
        verifyDeadPokemonP2();

        if (isPlayer1Dead && isPlayer2Dead) {
            addHistory("\nEgalité ?? (⊙_⊙)？ comment ?? Pfff hacker va !");
            return;
        }

        if (isPlayer1Dead) {
            addHistory("\nLooser ta perdue xD");
            return;
        }

        if (isPlayer2Dead) {
            addHistory(
                    "\nAh euh... c'était pas prévue ça... "
                    + "bas... bien joué... je crois"
            );
        }
    }
    private void verifyDeadPokemonP1() {
        if (player1.getActualPokemon().getHp() == 0) {
            for(int i = 0; i < player1.getPokemonTeam().size(); i++) {
                if (player1.getPokemonTeam().get(i).getHp() > 0) {
                    player1.setActualPokemon(player1.getPokemonTeam().get(i));
                    return;
                }
            }

            isPlayer1Dead = true;
        }
    }
    private void verifyDeadPokemonP2() {
        if (player2.getActualPokemon().getHp() == 0) {
            for(int i = 0; i < player2.getPokemonTeam().size(); i++) {
                if (player2.getPokemonTeam().get(i).getHp() > 0) {
                    player2.setActualPokemon(player2.getPokemonTeam().get(i));
                    return;
                }
            }

            isPlayer2Dead = true;
        }
    }

    private void updatePlayer1() {
        updatePlayer1PokemonName();
        updatePlayer1PokemonHp();
        updatePlayer1Moves();
        updatePlayer1Pokemons();
    }
    private void updatePlayer2() {
        updatePlayer2PokemonName();
        updatePlayer2PokemonHp();
        updatePlayer2Pokemons();
    }

    private void updatePlayer1PokemonName() {
        String text = player1.getActualPokemon().getName();

        for (Type type : player1.getActualPokemon().getTypes()) {
            text += " " + type.getName();
        }

        if (player1.getActualPokemon().getStatuEffect().getName() != "no") {
            text += " ("
                    + player1.getActualPokemon().getStatuEffect().getName()
                    + ")";
        }

        player1PokemonName.setText(text);
    }
    private void updatePlayer1PokemonHp() {
        int actualHp = player1.getActualPokemon().getHp();
        int maxHp = player1.getActualPokemon().getMaxHp();

        player1HpBar.setProgress((double) actualHp / maxHp);
        player1Hp.setText(actualHp + " / " + maxHp);
    }
    private void updatePlayer1Moves() {
        movesBox.getChildren().clear();

        for(Move move : player1.getActualPokemon().
                getSelectedMoves().getMoves()
        ) {
            Button moveButton = new Button();
            moveButton.setText(
                    move.getName() + " "
                    + move.getPowerPoint() + " / "
                    + move.getPowerPointMax()
            );
            moveButton.getStyleClass().add(move.getType().getName());
            moveButton.getStyleClass().add(move.getSpecialType());

            if (!isPlayer1Dead && !isPlayer2Dead && move.getPowerPoint() > 0) {
                moveButton.setOnMouseClicked(event -> attack(move));
            }

            movesBox.getChildren().add(moveButton);
        }
    }
    private void updatePlayer1Pokemons() {
        player1PokemonsBox.getChildren().clear();

        for(Pokemon pokemon : player1.getPokemonTeam()) {
            Button pokemonButton = new Button();
            pokemonButton.setText(
                    pokemon.getName() + "\n"
                    + pokemon.getHp() + " / "
                    + pokemon.getMaxHp()
            );

            if (!isPlayer1Dead && !isPlayer2Dead
                    && pokemon.getHp() > 0
                    && pokemon != player1.getActualPokemon()
            ) {
                pokemonButton.setOnMouseClicked(event -> {
                    player1.setActualPokemon(pokemon);
                    attack(new Move());
                });
            }

            player1PokemonsBox.getChildren().add(pokemonButton);
        }
    }

    private void updatePlayer2PokemonName() {
        String name = player2.getActualPokemon().getName();
        String types = "";

        for (Type type : player2.getActualPokemon().getTypes()) {
            name += " " + type.getName();
        }

        if (player2.getActualPokemon().getStatuEffect().getName() != "no") {
            name += " ("
                    + player2.getActualPokemon().getStatuEffect().getName()
                    + ")";
        }

        player2PokemonName.setText(name);
    }
    private void updatePlayer2PokemonHp() {
        int actualHp = player2.getActualPokemon().getHp();
        int maxHp = player2.getActualPokemon().getMaxHp();

        player2HpBar.setProgress((double) actualHp / maxHp);
        player2Hp.setText(actualHp + " / " + maxHp);
    }
    private void updatePlayer2Pokemons() {
        player2PokemonsBox.getChildren().clear();

        for(Pokemon pokemon : player2.getPokemonTeam()) {
            Button pokemonButton = new Button();
            pokemonButton.setText(
                    pokemon.getName() + "\n"
                    + pokemon.getHp() + " / "
                    + pokemon.getMaxHp()
            );

            player2PokemonsBox.getChildren().add(pokemonButton);
        }
    }

    private void addHistory(String text) {
        battleHistory.appendText("\n" + text);
        battleHistory.setScrollTop(Double.MAX_VALUE);
    }
    private void addHistory(RoundHistory history) {
        battleHistory.appendText(history.toString());
        battleHistory.setScrollTop(Double.MAX_VALUE);
    }
}
