package com.factoriaf5.kata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}