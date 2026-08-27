# Kata RPG Combat

## Índice
- [Descripción](#descripción)
- [Desarrollo del ejercicio](#desarrollo-del-ejercicio)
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

## Desarrollo del ejercicio

### Iteración 1 — Atributos básicos

**El enunciado pide:** que todo Character tenga Health (1000), Level (1) y estado Alive al crearse; que pueda infligir daño (restando de la vida, y muriendo si llega a 0) y curar (sin superar 1000, sin poder curar a un muerto).

**Para ello hemos hecho:** una clase `Character` con esos tres atributos privados y valores por defecto, un método `dealDamage()` que resta vida y comprueba si llega a 0 para marcar `alive = false`, y un método `heal()` que suma vida con un clamp a 1000 y comprueba que el objetivo esté vivo antes de curar.

**Porque:** cada regla se implementó guiada por un test que fallaba primero (por ejemplo, `damageExceedingHealthKillsTheCharacterAtZeroHealth`), siguiendo TDD real — el código solo existe porque un test lo exigió.

### Iteración 2 — Restricciones y modificadores de nivel

**El enunciado pide:** que un Character no pueda dañarse a sí mismo ni curar a otros (solo a sí mismo), y que el daño varíe ±50% según la diferencia de nivel.

**Para ello hemos hecho:** una comprobación `this == target` al principio de `dealDamage()` y `heal()`, y un método privado `calculateDamage()` que compara niveles y aplica el multiplicador correspondiente.

**Porque:** extraer `calculateDamage()` a un método aparte responde a una necesidad de diseño: mantener la complejidad ciclomática baja (el `pom.xml` de la plantilla la limita) y separar responsabilidades.

### Iteración 3 — Rango de ataque

**El enunciado pide:** que los personajes tengan un rango máximo de ataque (2m melee, 20m ranged) y que deban estar dentro de ese rango para dañar.

**Para ello hemos hecho:** un campo `maxRange` (por defecto 2), constructores sobrecargados (`Character(level)`, `Character(level, maxRange)`), y una sobrecarga de `dealDamage()` que acepta una `distance` y no hace nada si supera `maxRange`.

**Porque:** la sobrecarga de métodos y constructores mantiene la API compatible con el código anterior (los tests de las iteraciones 1 y 2 siguen funcionando sin tocarlos) mientras se añade la nueva funcionalidad.

### Iteración 4 — Facciones

**El enunciado pide:** que los personajes puedan pertenecer a facciones, que los de la misma facción sean aliados, que los aliados no puedan dañarse entre sí pero sí curarse.

**Para ello hemos hecho:** un `Set<String> factions`, métodos `join()`/`leave()`/`isInFaction()`, y un método privado `isAllyOf()` que comprueba si dos personajes comparten alguna facción — usado tanto en `dealDamage()` como en `heal()`.

**Porque:** un `Set` evita duplicados de forma natural, y reutilizar `isAllyOf()` en ambos métodos evita duplicar la lógica de comparación de facciones en dos sitios distintos.

### Iteración 5 — Objetos no-personaje (props)

**El enunciado pide:** que se pueda dañar objetos sin comportamiento de personaje (props), que no se curan ni atacan ni pertenecen a facciones, y que se destruyan al llegar a 0 de vida.

**Para ello hemos hecho:** una interfaz `Damageable` que implementan tanto `Character` como la nueva clase `Prop`; y cambiado el tipo del parámetro `target` en `dealDamage()` de `Character` a `Damageable`, usando `instanceof Character` solo donde hacen falta las reglas específicas (nivel, aliados).

**Porque:** esto es polimorfismo — `dealDamage()` no necesita saber si el objetivo es un Character o un árbol, solo que puede recibir daño. Es la forma correcta de modelar "cosas dañables" sin forzar a `Prop` a heredar comportamiento que no le corresponde.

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

### Sobre el resto del enunciado

- **Commit convention:** cada commit usa un prefijo (`feat:`, `fix:`, `docs:`) y describe la funcionalidad resultante de ese ciclo TDD, no el proceso interno.
- **Coverage ≥70%:** el `pom.xml` trae JaCoCo configurado con umbrales verificables automáticamente en el build; el resultado final es 92.97%, bien por encima del mínimo.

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