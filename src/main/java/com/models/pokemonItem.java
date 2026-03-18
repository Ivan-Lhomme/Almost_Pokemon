package com.models;

public class pokemonItem {
    private final String name;
    private final String description;
    private final IEffect effect;

    public pokemonItem(String name, String description, IEffect effect) {
        this.name = name;
        this.description = description;
        this.effect = effect;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public IEffect getEffect() {
        return effect;
    }
}