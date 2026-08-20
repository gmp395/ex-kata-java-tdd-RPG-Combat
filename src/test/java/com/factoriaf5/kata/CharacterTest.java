package com.factoriaf5.kata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;


public class CharacterTest {

    @Test
    public void aNewCharacterStartsWith1000Health() {
        Character character = new Character();
        assertEquals(1000, character.getHealth());
    }

        @Test
    public void aNewCharacterStartsAtLevel1() {
        Character character = new Character();
        assertEquals(1, character.getLevel());
    }

        @Test
    public void aNewCharacterStartsAlive() {
        Character character = new Character();
        assertTrue(character.isAlive());
    }

        @Test
    public void dealingDamageReducesTargetHealth() {
        Character attacker = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 300);

        assertEquals(700, target.getHealth());
    }

        @Test
    public void damageExceedingHealthKillsTheCharacterAtZeroHealth() {
        Character attacker = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 1500);

        assertEquals(0, target.getHealth());
        assertFalse(target.isAlive());
    }

        @Test
    public void healingIncreasesTargetHealth() {
        Character healer = new Character();
        Character target = new Character();
        Character attacker = new Character();

        attacker.dealDamage(target, 300);
        healer.heal(target, 200);

        assertEquals(900, target.getHealth());
    }

        @Test
    public void healingDoesNotExceedMaxHealth() {
        Character healer = new Character();
        Character target = new Character();

        healer.heal(target, 500);

        assertEquals(1000, target.getHealth());
    }

        @Test
    public void deadCharactersCannotBeHealed() {
        Character attacker = new Character();
        Character healer = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 1500); // el objetivo muere, Health = 0
        healer.heal(target, 200);

        assertEquals(0, target.getHealth());
        assertFalse(target.isAlive());
    }

        @Test
    public void aCharacterCannotDealDamageToItself() {
        Character character = new Character();

        character.dealDamage(character, 300);

        assertEquals(1000, character.getHealth());
    }
}
