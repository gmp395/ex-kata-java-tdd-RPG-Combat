package com.factoriaf5.kata;

public class Character {

    private int health = 1000;
    private int level = 1;
    private boolean alive = true;

    public Character() {
    }

    public Character(int level) {
        this.level = level;
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    public boolean isAlive() {
        return alive;
    }

        public void dealDamage(Character target, int damage) {
        if (this == target) {
            return;
        }
        int finalDamage = damage;
        if (target.level - this.level >= 5) {
            finalDamage = (int) (damage * 0.5);
        } else if (this.level - target.level >= 5) {
            finalDamage = (int) (damage * 1.5);
        }
        target.health -= finalDamage;
        if (target.health <= 0) {
            target.health = 0;
            target.alive = false;
        }
    }

    public void heal(Character target, int amount) {
        if (this != target) {
            return;
        }
        if (!target.alive) {
            return;
        }
        target.health += amount;
        if (target.health > 1000) {
            target.health = 1000;
        }
    }

}