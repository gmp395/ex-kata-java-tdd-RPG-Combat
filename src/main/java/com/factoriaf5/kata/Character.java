package com.factoriaf5.kata;

public class Character {

    private int health = 1000;
    private int level = 1;
    private boolean alive = true;
    private int maxRange = 2;

        public Character() {
    }

    public Character(int level) {
        this.level = level;
    }

    public Character(int level, int maxRange) {
        this.level = level;
        this.maxRange = maxRange;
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
        dealDamage(target, damage, 0);
    }

    public void dealDamage(Character target, int damage, int distance) {
        if (this == target) {
            return;
        }
        if (distance > this.maxRange) {
            return;
        }
        int finalDamage = calculateDamage(target, damage);
        target.health -= finalDamage;
        if (target.health <= 0) {
            target.health = 0;
            target.alive = false;
        }
    }

    private int calculateDamage(Character target, int damage) {
        if (target.level - this.level >= 5) {
            return (int) (damage * 0.5);
        }
        if (this.level - target.level >= 5) {
            return (int) (damage * 1.5);
        }
        return damage;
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