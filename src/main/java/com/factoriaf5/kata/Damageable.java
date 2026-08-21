package com.factoriaf5.kata;

public interface Damageable {
    int getHealth();
    void takeDamage(int amount);
    boolean isDestroyed();
}