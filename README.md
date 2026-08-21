# Kata RPG Combat

## Índice
- [Descripción](#descripción)
- [Diagrama de clases](#diagrama-de-clases)
- [Instalación](#instalación)
- [Testing](#testing)
- [Autora](#autora)
- [Enunciado original](#enunciado-original)

## Descripción

Kata de TDD en Java que implementa un sistema de combate simplificado para un juego de rol (RPG). El ejercicio se desarrolla en 5 iteraciones progresivas, cada una añadiendo nuevas reglas de combate mediante el ciclo rojo-verde-refactor:

1. **Atributos básicos**: los personajes tienen vida, nivel y estado (vivo/muerto), pueden infligir daño y curarse.
2. **Restricciones**: un personaje no puede dañarse a sí mismo ni curar a otros; el daño varía según la diferencia de nivel entre atacante y objetivo.
3. **Rango de ataque**: los personajes cuerpo a cuerpo (melee) y a distancia (ranged) tienen alcances distintos.
4. **Facciones**: los personajes pueden unirse a facciones; los aliados no pueden dañarse entre sí, pero sí curarse.
5. **Objetos no-personaje**: elementos del escenario (props) pueden recibir daño y ser destruidos, sin curarse ni atacar.

## Diagrama de clases

```mermaid
classDiagram
    class Damageable {
        <<interface>>
        +getHealth() int
        +takeDamage(amount int)
        +isDestroyed() boolean
    }

    class Character {
        -health int
        -level int
        -alive boolean
        -maxRange int
        -factions Set~String~
        +dealDamage(target Damageable, damage int, distance int)
        +heal(target Character, amount int)
        +join(faction String)
        +leave(faction String)
        +isInFaction(faction String) boolean
    }

    class Prop {
        -health int
    }

    Damageable <|.. Character
    Damageable <|.. Prop
```

## Instalación

Clona el repositorio:

```bash
git clone https://github.com/gmp395/ex-kata-java-tdd-RPG-Combat.git
```

Requiere Java 21 y Maven.

## Testing

El proyecto cuenta con 25 tests (23 propios de las 5 iteraciones + 2 de plantilla), todos superados, con una cobertura total del 92.97%.

<a href="./screenshots/01-image-test-coverage.png">
  <img src="./screenshots/01-image-test-coverage.png" alt="Resultados de los tests y cobertura" width="500">
</a>

Para ejecutar los tests:

```bash
mvn test
```

## Autora

**Gema Miguel**  
[GitHub](https://github.com/gmp395)

## Enunciado original

# Kata RPG Combat
Background This is a fun kata that has the programmer building simple combat rules, as for a role-playing game (RPG). It is implemented as a sequence of iterations. The domain doesn't include a map kills or any other character sapart from their ability to damage and heal one another.
### Required
- Minimum Java 21
### DevDependency
- JUnit
- Hamcrest
### Installation
Just clone the Kata

### Instructions
Complete each iteration before reading the next one. It's recommended you perform this kata with a pairing partner and while writing tests.

1. **Iteration One**:
    - All Characters, when created, have:
        - Health, starting at 1000
        - Level, starting at 1
        - May be Alive or Dead, starting Alive
    - Characters can Deal Damage to Characters.
        - Damage is subtracted from Health
        - When damage received exceeds current Health, Health becomes 0 and the character dies
    - A Character can Heal a Character.
        - Dead characters cannot be healed
        - Healing cannot raise health above 1000

2. **Iteration Two**:
    - A Character cannot Deal Damage to itself.
    - A Character can only Heal itself.
    - When dealing damage:
        - If the target is 5 or more Levels above the attacker, Damage is reduced by 50%
        - If the target is 5 or more levels below the attacker, Damage is increased by 50%

3. **Iteration Three**:
    - Characters have an attack Max Range.
    - Melee fighters have a range of 2 meters.
    - Ranged fighters have a range of 20 meters.
    - Characters must be in range to deal damage to a target.

4. **Iteration Four**:
    - Characters may belong to one or more Factions.
        - Newly created Characters belong to no Faction.
    - A Character may Join or Leave one or more Factions.
    - Players belonging to the same Faction are considered Allies.
    - Allies cannot Deal Damage to one another.
    - Allies can Heal one another.

5. **Iteration Five**:
    - Characters can damage non-character things (props).
        - Anything that has Health may be a target
        - These things cannot be Healed and they do not Deal Damage
        - These things do not belong to Factions; they are neutral
        - When reduced to 0 Health, things are Destroyed
        - As an example, you may create a Tree with 2000 Health