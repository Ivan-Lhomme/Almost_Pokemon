package com;

import com.controllers.AbstractController;
import com.lists.Moves;
import com.lists.Pokemons;
import com.lists.RoundData;
import com.lists.Types;
import com.models.*;
import com.status.NoEffect;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;
import java.net.URL;

public class Game {
    private final Types types;
    private final Moves moves;
    private final Pokemons pokemons;

    private int roundNumber;

    private final Player player;
    private final Bot bot;
    private Image event;

    public Game() {
        types = new Types();
        moves = new Moves(types);
        pokemons = new Pokemons(types, moves);

        roundNumber = 0;

        player = new Player();
        bot = new Bot();
    }

    public Pokemons getPokemons() {
        return pokemons;
    }
    public Bot getBot() {
        return bot;
    }
    public Player getPlayer() {
        return player;
    }

    public RoundHistory nextRound(Move player1Move, Move player2Move) {
        RoundHistory history = new RoundHistory(roundNumber);
        RoundData roundData = new RoundData(
                new RoundPlayerData(
                        player, player.getActualPokemon(),
                        player1Move, bot
                ),
                new RoundPlayerData(
                        bot, bot.getActualPokemon(),
                        player2Move, player
                )
        );

        startRound(roundData, history);
        round(roundData, history);
        endRound(roundData, history);

        roundNumber++;
        return history;
    }

    private void startRound(RoundData roundData, RoundHistory history) {
        for (RoundPlayerData playerData : roundData.getList()) {
            if (playerData.getUsedMove().getEffect() != null) {
                playerData.getUsedMove().getEffect().onStartRound(
                        roundData,
                        playerData.getActualPokemon(),
                        playerData.getTarget().getActualPokemon(),
                        history
                );
            } else {
                history.addHistory(
                        "Pokemon switch : "
                        + playerData.getActualPokemon().getName()
                );
            }
            playerData.getActualPokemon().getStatuEffect().onStartRound(
                    roundData,
                    playerData.getActualPokemon(),
                    playerData.getTarget().getActualPokemon(),
                    history
            );
        }
    }
    private void round(RoundData roundData, RoundHistory history) {
        for (RoundPlayerData playerData : roundData.getList()) {
            if (playerData.getUsedMove().getEffect() != null
                    && playerData.getActualPokemon().getHp() > 0
            ) {
                playerData.getPlayer().attack(playerData, history);
            }

            playerData.getActualPokemon().getStatuEffect().onRound(
                    playerData, history
            );
        }
    }
    private void endRound(RoundData roundData, RoundHistory history) {
        for (RoundPlayerData playerData : roundData.getList()) {
            Pokemon actualPokemon = playerData.getActualPokemon();

            if (playerData.getUsedMove().getEffect() != null) {
                playerData.getUsedMove().getEffect().onEndRound(
                        roundData,
                        actualPokemon,
                        playerData.getTarget().getActualPokemon(),
                        history
                );
            }
            actualPokemon.getStatuEffect().onEndRound(
                    roundData,
                    actualPokemon,
                    playerData.getTarget().getActualPokemon(),
                    history
            );

            if (!(actualPokemon.getStatuEffect() instanceof NoEffect)) {
                history.addHistory(
                        actualPokemon.getName() + " souffre de "
                        + actualPokemon.getStatuEffect().getName()
                );
            }

            if (actualPokemon.getHp() == 0) {
                history.addHistory(
                        actualPokemon.getName() + " est KO ! NOOO"
                );
            }
        }
    }

    public void switchScene(ActionEvent event, String sceneName)
            throws Exception
    {
        try {
            Stage stage = (Stage)
                    ((Node) event.getSource())
                            .getScene()
                            .getWindow();

            URL url = getClass().getResource("/"+sceneName+".fxml");
            FXMLLoader fxmlLoader = new FXMLLoader(url);

            final Parent root = fxmlLoader.load();
            final Scene scene = new Scene(root, 800, 700);
            scene.getStylesheets()
                .add(getClass().getResource(
                        "/assets/css/"+sceneName+".css").toExternalForm()
                );

            AbstractController controller = fxmlLoader.getController();
            controller.setGame(this);
            controller.onLoad();

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println(e);
            throw new Exception(e);
        }
    }
}
