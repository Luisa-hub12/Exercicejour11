# Correction · ☕ La Machine à Café Hantée (`CoffeeMachine.java`)

> **Note pour l'animateur :** ce fichier est placé en dehors du dossier `exercice-cqs/` pour ne pas donner la solution aux étudiants si tu publies `exercice-cqs/` sur GitHub.

---

## Exercice 1 · Facile (lecture sans effet de bord)

On supprime la consommation d'eau dans `getWaterMl()` : une lecture ne doit rien modifier.

```java
public int getWaterMl() {
    return waterMl;
}
```

---

## Exercice 2 · Moyen (CQS + encapsulation)

1. On protège les attributs en **`private`** :

```java
private int waterMl = 500;
private int beansGrams = 50;
private int coffeesMade = 0;
```

2. On enlève `coffeesMade++;` de `isReady()` (Requête pure) :

```java
public boolean isReady() {
    return waterMl >= 50 && beansGrams >= 7;
}
```

3. On passe les Commandes en **`void`** (elles agissent, elles ne retournent plus `getStatus()`) :

```java
public void refillWater(int ml) {
    waterMl += ml;
}

public void addBeans(int grams) {
    beansGrams += grams;
}

public void brewEspresso() {
    // ...
}

public void brewDoubleEspresso() {
    // ...
}
```

---

## Exercice 3 · Difficile (vérifier avant d'agir + factorisation)

On factorise dans `brew(int waterNeeded, int beansNeeded)` et on vérifie **toutes** les conditions **avant** de modifier les stocks :

```java
public void brewEspresso() {
    brew(50, 7);
}

public void brewDoubleEspresso() {
    brew(100, 14);
}

private void brew(int waterNeeded, int beansNeeded) {
    if (waterMl < waterNeeded) {
        throw new IllegalStateException("Pas assez d'eau");
    }
    if (beansGrams < beansNeeded) {
        throw new IllegalStateException("Pas assez de grains");
    }

    waterMl -= waterNeeded;
    beansGrams -= beansNeeded;
    coffeesMade++;
}
```

---

## Code complet final (`CoffeeMachine.java`)

```java
package coffee;

public class CoffeeMachine {
    private int waterMl = 500;
    private int beansGrams = 50;
    private int coffeesMade = 0;

    public int getWaterMl() {
        return waterMl;
    }

    public int getBeansGrams() {
        return beansGrams;
    }

    public int getCoffeesMade() {
        return coffeesMade;
    }

    public boolean isReady() {
        return waterMl >= 50 && beansGrams >= 7;
    }

    public String getStatus() {
        return "Eau: " + waterMl + "ml, Grains: " + beansGrams + "g, Cafés: " + coffeesMade;
    }

    public void refillWater(int ml) {
        waterMl += ml;
    }

    public void addBeans(int grams) {
        beansGrams += grams;
    }

    public void brewEspresso() {
        brew(50, 7);
    }

    public void brewDoubleEspresso() {
        brew(100, 14);
    }

    private void brew(int waterNeeded, int beansNeeded) {
        if (waterMl < waterNeeded) {
            throw new IllegalStateException("Pas assez d'eau");
        }
        if (beansGrams < beansNeeded) {
            throw new IllegalStateException("Pas assez de grains");
        }

        waterMl -= waterNeeded;
        beansGrams -= beansNeeded;
        coffeesMade++;
    }

    public String executeSequence(String commands) {
        for (char cmd : commands.toCharArray()) {
            switch (cmd) {
                case 'E' -> brewEspresso();
                case 'D' -> brewDoubleEspresso();
                case 'R' -> {
                    refillWater(100);
                    addBeans(20);
                }
            }
        }
        return getStatus();
    }
}
```
