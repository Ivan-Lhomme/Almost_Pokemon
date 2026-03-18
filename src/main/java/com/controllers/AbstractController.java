package com.controllers;

import com.Game;

public abstract class AbstractController {
    protected Game game;

    public abstract void onLoad();

    public void setGame(Game game) {
        this.game = game;
    }
}
