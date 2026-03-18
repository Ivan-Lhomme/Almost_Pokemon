package com.models;

import com.lists.Moves;
import com.status.*;

import java.util.ArrayList;
import java.util.Random;

public class Pokemon {
    private String name;
    private int hp;
    private int maxHp;
    private int attack;
    private int specialAttack;
    private int defense;
    private int specialDefense;
    private int speed;
    private ArrayList<Type> types;
    private Moves moves;
    private Moves selectedMoves;
    private StatuEffect statuEffect;

    private int attackStage = 0;
    private int defenseStage = 0;
    private int specialAttackStage = 0;
    private int specialDefenseStage = 0;
    private int speedStage = 0;

    public Pokemon() {}
    public Pokemon(
            String name,
            int hp,
            int attack, int specialAttack,
            int defense, int specialDefense,
            int speed,
            ArrayList<Type> types,
            Moves moves
    ) {
        this.name = name.toLowerCase();
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.specialAttack = specialAttack;
        this.defense = defense;
        this.specialDefense = specialDefense;
        this.speed = speed;
        this.types = types;
        this.moves = moves;
        selectedMoves = new Moves();
        statuEffect = new NoEffect();
    }
    public Pokemon(
            String name,
            int hp,
            int attack, int specialAttack,
            int defense, int specialDefense,
            int speed,
            ArrayList<Type> types,
            Moves moves,
            Moves selectedMoves
    ) {
        this.name = name.toLowerCase();
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.specialAttack = specialAttack;
        this.defense = defense;
        this.specialDefense = specialDefense;
        this.speed = speed;
        this.types = types;
        this.moves = moves;
        this.selectedMoves = selectedMoves;
        statuEffect = new NoEffect();
    }

    public String getName() {
        return name;
    }
    public int getHp() {
        return hp;
    }
    public int getMaxHp() {
        return maxHp;
    }
    public int getSpecialAttack() {
        return specialAttack;
    }
    public int getDefense() {
        return defense;
    }
    public int getSpecialDefense() {
        return specialDefense;
    }
    public ArrayList<Type> getTypes() {
        return types;
    }
    public Moves getMoves() {
        return moves;
    }
    public Moves getSelectedMoves() {
        return selectedMoves;
    }
    public StatuEffect getStatuEffect() {
        return statuEffect;
    }

    public int getAttack() {
        return attack;
    }
    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setStatuEffect(StatuEffect statuEffect) {
        this.statuEffect = statuEffect;
    }

    public void removeEffect() {
        statuEffect = new NoEffect();
    }
    public void takeDamage(int damage) {
        if ((hp - damage) >= 0) {
            hp -= damage;
        } else {
            hp = 0;

        }
    }

    public void modifyStatStage(String statName, int amount) {
        switch (statName.toLowerCase()) {
            case "attack":
                attackStage = Math.max(-6, Math.min(6, attackStage + amount));
                break;
            case "defense":
                defenseStage = Math.max(-6, Math.min(6, defenseStage + amount));
                break;
            case "specialattack":
                specialAttackStage = Math.max(-6, Math.min(6, specialAttackStage + amount));
                break;
            case "specialdefense":
                specialDefenseStage = Math.max(-6, Math.min(6, specialDefenseStage + amount));
                break;
            case "speed":
                speedStage = Math.max(-6, Math.min(6, speedStage + amount));
                break;
        }
    }
    private float getStatMultiplier(int stage) {
        if (stage > 0) {
            return (2.0f + stage) / 2.0f;
        } else if (stage < 0) {
            return 2.0f / (2.0f + Math.abs(stage));
        }
        return 1.0f;
    }

    public int getEffectiveAttack() { return (int)(attack * getStatMultiplier(attackStage)); }
    public int getEffectiveDefense() { return (int)(defense * getStatMultiplier(defenseStage)); }
    public int getEffectiveSpecialAttack() { return (int)(specialAttack * getStatMultiplier(specialAttackStage)); }
    public int getEffectiveSpecialDefense() { return (int)(specialDefense * getStatMultiplier(specialDefenseStage)); }
    public int getEffectiveSpeed() { return (int)(speed * getStatMultiplier(speedStage)); }

    public void attack(String moveName, Pokemon enemy) {
        Move actualMove = moves.findByName(moveName);

        if (actualMove.getAccuracy() >= (int)(Math.random() * 100)) {

            int numberOfHits = 1;

            if (actualMove.getEffect() instanceof com.effects.MultiHit) {
                com.effects.MultiHit multiHitEffect = (com.effects.MultiHit) actualMove.getEffect();
                numberOfHits = multiHitEffect.generateNumberOfHits();
                System.out.println(this.getName() + " utilise " + moveName + " et frappe " + numberOfHits + " fois !");
            }

            for (int i = 0; i < numberOfHits; i++) {
                int damage = 0;

                switch (actualMove.getSpecialType()) {
                    case "physical": {
                        damage = damageCalculator(
                                actualMove,
                                attack,
                                enemy.getDefense(),
                                enemy.getTypes()
                        );
                        break;
                    }
                    case "special": {
                        damage = damageCalculator(
                                actualMove,
                                specialAttack,
                                enemy.getSpecialDefense(),
                                enemy.getTypes()
                        );
                        break;
                    }
                }

                enemy.takeDamage(damage);
                System.out.println("L'attaque inflige " + damage + " dégâts !");

                if (enemy.getHp() <= 0) {
                    System.out.println(enemy.getName() + " est K.O. !");
                    break;
                }
            }

            actualMove.removePP();
        } else {
            System.out.println("L'attaque de " + this.getName() + " a échoué !");
        }
    }

    private int damageCalculator(
            Move move,
            int statAttack,
            int enemyDefence,
            ArrayList<Type> enemyTypes
    ) {
        Random random = new Random();
        float multiplier = multiplierCalculator(
                move.getType().getName(),
                enemyTypes
        );

        return (int)(move.getPower() *
                ((float)statAttack / enemyDefence) *
                multiplier *
                random.nextFloat(0.85F, 1.0F));
    }

    private float multiplierCalculator(
            String moveTypeName,
            ArrayList<Type> enemyTypes
    ) {
        float multiplier = 1;

        for (Type enemyType : enemyTypes) {
            for (String weaknessEnemyTypeName : enemyType.getWeakness()) {
                if (moveTypeName.equals(weaknessEnemyTypeName)) {
                    multiplier *= 2;
                }
            }

            for (String resistanceEnemyTypeName : enemyType.getResistance()) {
                if (moveTypeName.equals(resistanceEnemyTypeName)) {
                    multiplier *= 0.5F;
                }
            }

            for (String immuneEnemyTypeName : enemyType.getImmune()) {
                if (moveTypeName.equals(immuneEnemyTypeName)) {
                    multiplier *= 0;
                }
            }
        }

        return multiplier;
    }

    public void selecteRandomMoves() {
        if (moves.size() != 0) {
            Random random = new Random();
            int numberOfMove = random.nextInt(4);
            if (numberOfMove > moves.size()) numberOfMove = moves.size();

            for (int i = 0; i <= numberOfMove; i++) {
                Move randomMove;
                if (moves.size() <= 4) {
                    randomMove = moves.findByIndex(i);
                    if (selectedMoves.contain(randomMove)) randomMove = null;
                } else {
                    do {
                        randomMove = moves.findByIndex(
                                random.nextInt(moves.size())
                        );
                    } while (selectedMoves.contain(randomMove));
                }

                if (randomMove != null) {
                    selectedMoves.addMove(randomMove.copy());
                }
            }
        }
    }

    @Override
    public String toString() {
        return "name :" + name + " " +
                "hp :" + hp + " " +
                "maxHp :" + maxHp + " " +
                "attack :" + attack + " " +
                "specialAttack :" + specialAttack + " " +
                "defense :" + defense + " " +
                "specialDefense :" + specialDefense + " " +
                "speed :" + speed;
    }
    public Pokemon copy() {
        return new Pokemon(
                name,
                hp,
                attack, specialAttack,
                defense, specialDefense,
                speed,
                types,
                moves,
                selectedMoves.copy()
        );
    }

    public void heal(int healAmount) {
    }
}