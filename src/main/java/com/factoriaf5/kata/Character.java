package com.factoriaf5.kata;

import java.util.HashSet;
import java.util.Set;

public class Character implements Damageable {
    private int health = 1000;
    private int level = 1;
    private boolean alive = true;
    private int maxRange = 2;
    private Set<String> factions = new HashSet<>();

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

    public void dealDamage(Damageable target, int damage) {
        dealDamage(target, damage, 0);
    }

        public void dealDamage(Damageable target, int damage, int distance) {
        if (this == target) {
            return;
        }
        if (isProtectedAlly(target)) {
            return;
        }
        if (distance > this.maxRange) {
            return;
        }
        int finalDamage = target instanceof Character
                ? calculateDamage((Character) target, damage)
                : damage;
        target.takeDamage(finalDamage);
    }

    private boolean isProtectedAlly(Damageable target) {
        return target instanceof Character && isAllyOf((Character) target);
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

    private boolean isAllyOf(Character other) {
        for (String faction : this.factions) {
            if (other.factions.contains(faction)) {
                return true;
            }
        }
        return false;
    }

    public void heal(Character target, int amount) {
        if (this != target && !isAllyOf(target)) {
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

    public boolean isInFaction(String faction) {
        return factions.contains(faction);
    }

    public void join(String faction) {
        factions.add(faction);
    }

    public void leave(String faction) {
        factions.remove(faction);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health <= 0) {
            this.health = 0;
            this.alive = false;
        }
    }

    public boolean isDestroyed() {
        return !this.alive;
    }

}