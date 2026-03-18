package com.models;

import java.util.ArrayList;

public class Type {
    private String name;
    private ArrayList<String> weakness;
    private ArrayList<String> resistance;
    private ArrayList<String> immune;

    public Type(
            String name,
            ArrayList<String> weakness,
            ArrayList<String> resistance,
            ArrayList<String> immune
    ) {
        this.name = name.toLowerCase();
        this.weakness = weakness;
        this.resistance = resistance;
        this.immune = immune;
    }
    public Type(Type type) {
        this.name = type.getName();
        this.weakness = type.getWeakness();
        this.resistance = type.getResistance();
        this.immune = type.getImmune();
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getWeakness() {
        return weakness;
    }

    public ArrayList<String> getResistance() {
        return resistance;
    }

    public ArrayList<String> getImmune() {
        return immune;
    }

    @Override
    public String toString() {
        String result = "Name: " + name + "\n";

        result += "Weakness: ";
        for (String name : weakness) {
            result += name + "/";
        }

        result += "\nResistance: ";
        for (String name : resistance) {
            result += name + "/";
        }

        result += "\nImmune: ";
        for (String name : immune) {
            result += name + "/";
        }

        return result;
    }
    public Type copy() {
        return new Type(this);
    }
}
