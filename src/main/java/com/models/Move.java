package com.models;

public class Move {
    private String name;
    private int power;
    private int accuracy;
    private int powerPoint;
    private int powerPointMax;
    private Type type;
    private String specialType;
    private IEffect effect;

    public Move() {}
    public Move(Move move) {
        this.name = move.getName();
        this.power = move.getPower();
        this.accuracy = move.getAccuracy();
        this.powerPoint = move.getPowerPoint();
        this.powerPointMax = move.getPowerPointMax();
        this.type = move.getType().copy();
        this.specialType = move.getSpecialType();
        this.effect = move.getEffect();
    }
    public Move(
            String name,
            int power, int accuracy,
            int powerPoint,
            Type type, String specialType,
            IEffect effect
    ) {
        this.name = name.toLowerCase();
        this.power = power;
        this.accuracy = accuracy;
        this.powerPoint = powerPoint;
        this.powerPointMax = powerPoint;
        this.type = type;
        this.specialType = specialType.toLowerCase();
        this.effect = effect;
    }

    public String getName() {
        return name;
    }
    public int getPower() {
        return power;
    }
    public int getAccuracy() {
        return accuracy;
    }
    public int getPowerPoint() {
        return powerPoint;
    }
    public int getPowerPointMax() {
        return powerPointMax;
    }
    public Type getType() {
        return type;
    }
    public String getSpecialType() {
        return specialType;
    }
    public IEffect getEffect() {
        return effect;
    }

    public void removePP() {
        if (powerPoint <= 0) {
            return;
        }

        this.powerPoint--;
    }

    @Override
    public String toString() {
        return name;
    }
    public Move copy() {
        return new Move(this);
    }
}
