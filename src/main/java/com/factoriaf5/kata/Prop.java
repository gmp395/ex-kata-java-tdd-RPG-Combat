package com.factoriaf5.kata;

public class Prop implements Damageable {

    private int health;

    public Prop(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health <= 0) {
            this.health = 0;
        }
    }

    public boolean isDestroyed() {
        return this.health <= 0;
    }

}