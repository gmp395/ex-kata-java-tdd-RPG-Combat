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
        Character character = new Character();
        Character attacker = new Character();

        attacker.dealDamage(character, 300);
        character.heal(character, 200);

        assertEquals(900, character.getHealth());
    }

           @Test
    public void healingDoesNotExceedMaxHealth() {
        Character character = new Character();

        character.heal(character, 500);

        assertEquals(1000, character.getHealth());
    }

            @Test
    public void deadCharactersCannotBeHealed() {
        Character attacker = new Character();
        Character character = new Character();

        attacker.dealDamage(character, 1500); // el personaje muere, Health = 0
        character.heal(character, 200);

        assertEquals(0, character.getHealth());
        assertFalse(character.isAlive());
    }

        @Test
    public void aCharacterCannotDealDamageToItself() {
        Character character = new Character();

        character.dealDamage(character, 300);

        assertEquals(1000, character.getHealth());
    }

        @Test
    public void aCharacterCanOnlyHealItself() {
        Character attacker = new Character();
        Character healer = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 300);
        healer.heal(target, 200);

        assertEquals(700, target.getHealth());
    }
    @Test
    public void damageIsReducedBy50PercentWhenTargetIsAtLeast5LevelsAbove() {
        Character attacker = new Character(1);
        Character target = new Character(6);

        attacker.dealDamage(target, 300);

        assertEquals(850, target.getHealth());
    }

        @Test
    public void damageIsIncreasedBy50PercentWhenAttackerIsAtLeast5LevelsAbove() {
        Character attacker = new Character(6);
        Character target = new Character(1);

        attacker.dealDamage(target, 300);

        assertEquals(550, target.getHealth());
    }

        @Test
    public void aCharacterCanDealDamageWhenWithinRange() {
        Character attacker = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 300, 1);

        assertEquals(700, target.getHealth());
    }

        @Test
    public void aCharacterCannotDealDamageWhenOutOfRange() {
        Character attacker = new Character();
        Character target = new Character();

        attacker.dealDamage(target, 300, 3);

        assertEquals(1000, target.getHealth());
    }

        @Test
    public void aRangedCharacterCanDealDamageAtLongDistance() {
        Character attacker = new Character(1, 20);
        Character target = new Character();

        attacker.dealDamage(target, 300, 15);

        assertEquals(700, target.getHealth());
    }

        @Test
    public void aNewCharacterBelongsToNoFaction() {
        Character character = new Character();

        assertFalse(character.isInFaction("Orcs"));
    }

        @Test
    public void aCharacterCanJoinAFaction() {
        Character character = new Character();

        character.join("Orcs");

        assertTrue(character.isInFaction("Orcs"));
    }

    @Test
    public void aCharacterCanLeaveAFaction() {
        Character character = new Character();
        character.join("Orcs");

        character.leave("Orcs");

        assertFalse(character.isInFaction("Orcs"));
    }

        @Test
    public void alliesCannotDealDamageToEachOther() {
        Character attacker = new Character();
        Character target = new Character();
        attacker.join("Orcs");
        target.join("Orcs");

        attacker.dealDamage(target, 300);

        assertEquals(1000, target.getHealth());
    }

        @Test
    public void alliesCanHealEachOther() {
        Character healer = new Character();
        Character attacker = new Character();
        Character target = new Character();
        healer.join("Orcs");
        target.join("Orcs");

        attacker.dealDamage(target, 300);
        healer.heal(target, 200);

        assertEquals(900, target.getHealth());
    }

        @Test
    public void aPropTakesDamageAndCanBeDestroyed() {
        Prop tree = new Prop(2000);

        tree.takeDamage(2500);

        assertEquals(0, tree.getHealth());
        assertTrue(tree.isDestroyed());
    }

        @Test
    public void aCharacterCanDamageAProp() {
        Character attacker = new Character();
        Prop tree = new Prop(2000);

        attacker.dealDamage(tree, 300, 1);

        assertEquals(1700, tree.getHealth());
    }

}
