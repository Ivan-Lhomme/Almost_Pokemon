package com.controllers;

import com.Game;
import javafx.event.ActionEvent;

public class MenuController extends AbstractController {
    public void initialize() {
        game = new Game();
    }

    public void switchScene(ActionEvent event) throws Exception {
        game.switchScene(event, "TeamMenu");
    }

    @Override
    public void onLoad() {}
}
