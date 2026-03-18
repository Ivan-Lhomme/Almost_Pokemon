package com.controllers;

import com.Game;
import com.lists.Moves;
import com.models.Move;
import com.models.Pokemon;
import com.models.Type;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.ArrayList;

public class TeamMenuController extends AbstractController {
    private Boolean isFromPokedex;
    private Pokemon selectedPokemon;
    private Moves selectedMoves;

    @FXML private TableView<Pokemon> pokedexTable;
    @FXML private TableColumn<Pokemon, String> nameColumn;
    @FXML private TableColumn<Pokemon, Integer> hpColumn;
    @FXML private TableColumn<Pokemon, Integer> attackColumn;
    @FXML private TableColumn<Pokemon, Integer> defenseColumn;
    @FXML private TableColumn<Pokemon, Integer> spAttackColumn;
    @FXML private TableColumn<Pokemon, Integer> spDefenseColumn;
    @FXML private TableColumn<Pokemon, Integer> speedColumn;

    @FXML private HBox team;
    @FXML public Button addButton;

    @FXML private Text pokemonName;
    @FXML private Text pokemonTypes;
    @FXML private VBox moveList;
    @FXML private VBox stats;

    @Override
    public void onLoad() {
        isFromPokedex = true;
        for (Pokemon pokemon : game.getPokemons().getListSort()) {
            nameColumn.setCellValueFactory(
                    new PropertyValueFactory<>("name")
            );
            hpColumn.setCellValueFactory(
                    new PropertyValueFactory<>("hp")
            );
            attackColumn.setCellValueFactory(
                    new PropertyValueFactory<>("attack")
            );
            defenseColumn.setCellValueFactory(
                    new PropertyValueFactory<>("defense")
            );
            spAttackColumn.setCellValueFactory(
                    new PropertyValueFactory<>("specialAttack")
            );
            spDefenseColumn.setCellValueFactory(
                    new PropertyValueFactory<>("specialDefense")
            );
            speedColumn.setCellValueFactory(
                    new PropertyValueFactory<>("speed")
            );

            ObservableList<Pokemon> data = FXCollections.observableArrayList(
                    game.getPokemons().getListSort()
            );

            pokedexTable.setItems(data);

            pokedexTable.setOnMouseClicked(event -> {
                isFromPokedex = true;
                selectPokemon(
                        pokedexTable.getSelectionModel().getSelectedItem()
                );
            });
        }
    }
    public void start(ActionEvent event) throws Exception {
        if (!game.getPlayer().getPokemonTeam().isEmpty()) {
            game.getBot().randomTeam(game.getPokemons());
            game.switchScene(event, "Battle");
        }
    }

    public void addRandomTeam() {
        game.getPlayer().randomTeam(game.getPokemons());

        updateTeam();
        selectNone();
    }
    public void addPokemon() {
        if (selectedPokemon != null
                && game.getPlayer().getPokemonTeam().size() < 6
        ) {
            Pokemon newPokemon = selectedPokemon.copy();

            for(int i = 0; i < moveList.getChildren().size(); i++) {
                ComboBox<Move> comboBox =
                        (ComboBox<Move>) moveList.getChildren().get(i);
                if (comboBox.getValue() != null) {
                    newPokemon.getSelectedMoves().swapMove(
                            newPokemon.getSelectedMoves().findByIndex(i),
                            comboBox.getValue()
                    );
                }
            }

            game.getPlayer().addPokemon(newPokemon);
        }

        updateTeam();
    }
    public void delPokemon() {
        if (selectedPokemon != null
                && !game.getPlayer().getPokemonTeam().isEmpty()
        ) {
            game.getPlayer().delPokemon(selectedPokemon);
            selectNone();
        }

        updateTeam();
    }

    public void selectPokemon(Pokemon pokemon) {
        if (isFromPokedex && pokemon.getName() != null) {
            selectedPokemon = pokemon.copy();
            selectedMoves = selectedPokemon.getSelectedMoves().copy();
        } else {
            selectedPokemon = pokemon;
            selectedMoves = selectedPokemon.getSelectedMoves();
        }

        updateName();
        updateTypes();
        updateItems();
        updateMoves();
        updateStats();
    }
    public void selectNone() {
        selectPokemon(new Pokemon());
    }

    public void updateTeam() {
        team.getChildren().clear();

        for(Pokemon pokemon : game.getPlayer().getPokemonTeam()) {
            Button pokemonSelector = new Button();
            pokemonSelector.setText(pokemon.getName());
            pokemonSelector.setOnMouseClicked(
                    event -> {
                        isFromPokedex = false;
                        selectPokemon(pokemon);
                    }
            );

            team.getChildren().add(pokemonSelector);
        }

        if (game.getPlayer().getPokemonTeam().size() < 6) {
            team.getChildren().add(addButton);
        }
    }
    public void updateName() {
        pokemonName.setText(selectedPokemon.getName());
    }
    public void updateTypes() {
        pokemonTypes.setText("");
        try {
            for (Type type : selectedPokemon.getTypes()) {
                pokemonTypes.setText(
                        pokemonTypes.getText() + " " + type.getName()
                );
            }
        } catch (Exception _) {}
    }
    public void updateItems() {}
    public void updateMoves() {
        for(int i = 0; i < moveList.getChildren().size(); i++) {
            ComboBox<Move> comboBox =
                    (ComboBox<Move>) moveList.getChildren().get(i);

            if (selectedPokemon.getMoves() != null) {
                ArrayList<Move> sortMoves = sortMoves(
                        selectedPokemon.getMoves().getMoves()
                );

                ObservableList<Move> moves =
                        FXCollections.observableArrayList(sortMoves);
                comboBox.setItems(moves);
            }

            comboBox.setValue(null);
            setComboValues(comboBox, i);
            addComboBoxListener(comboBox);
        }
    }
    public void updateStats() {
        Text hp = (Text) stats.getChildren().get(1);
        Text attack = (Text) stats.getChildren().get(2);
        Text defense = (Text) stats.getChildren().get(3);
        Text specialAttack = (Text) stats.getChildren().get(4);
        Text specialDefense = (Text) stats.getChildren().get(5);
        Text speed = (Text) stats.getChildren().get(6);

        hp.setText("Hp : "+selectedPokemon.getHp());
        attack.setText("Atk : "+selectedPokemon.getAttack());
        defense.setText("Def : "+selectedPokemon.getDefense());
        specialAttack.setText("Spe.A : "+selectedPokemon.getSpecialAttack());
        specialDefense.setText("Spe.D : "+selectedPokemon.getSpecialDefense());
        speed.setText("Sp : "+selectedPokemon.getSpeed());
    }

    private ArrayList<Move> sortMoves(ArrayList<Move> moves) {
        ArrayList<Move> newMoves = new ArrayList<>(moves);
        newMoves.removeIf(move -> selectedMoves.contain(move));
        return newMoves;
    }
    private void setComboValues(ComboBox<Move> comboBox, int index) {
        try {
            comboBox.setValue(selectedMoves.findByIndex(index));
        } catch (Exception _) {}
    }
    private void addComboBoxListener(ComboBox<Move> comboBox) {
        if (!isFromPokedex) {
            ChangeListener<Move> existing =
                    (ChangeListener<Move>) comboBox.getProperties().get("listener");

            if (existing != null) {
                comboBox.valueProperty().removeListener(existing);
            }

            ChangeListener<Move> listener = (obs, oldMove, newMove) -> {
                if (newMove != null) {
                    selectedPokemon.getSelectedMoves().swapMove(oldMove, newMove);
                }
            };

            comboBox.valueProperty().addListener(listener);
            comboBox.getProperties().put("listener", listener);
        }
    }
}
