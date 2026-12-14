package coffee;

public class CoffeeMachine {
    public int waterMl = 500;
    public int beansGrams = 50;
    public int coffeesMade = 0;

    public int getWaterMl() {
        // Exercice 1 : une simple lecture qui consomme de l'eau !
        if (waterMl >= 10) {
            waterMl -= 10;
        }
        return waterMl;
    }

    public int getBeansGrams() {
        return beansGrams;
    }

    public int getCoffeesMade() {
        return coffeesMade;
    }

    public boolean isReady() {
        // Exercice 2 : une requête qui modifie coffeesMade !
        coffeesMade++;
        return waterMl >= 50 && beansGrams >= 7;
    }

    public String getStatus() {
        return "Eau: " + waterMl + "ml, Grains: " + beansGrams + "g, Cafés: " + coffeesMade;
    }

    // Exercice 2 : ces commandes retournent une observation (violation CQS)
    public String refillWater(int ml) {
        waterMl += ml;
        return getStatus();
    }

    public String addBeans(int grams) {
        beansGrams += grams;
        return getStatus();
    }

    // Piège Niveau 3 : duplication + modification partielle avant vérification !
    public String brewEspresso() {
        if (waterMl < 50) {
            throw new IllegalStateException("Pas assez d'eau");
        }
        waterMl -= 50;

        if (beansGrams < 7) {
            throw new IllegalStateException("Pas assez de grains");
        }
        beansGrams -= 7;
        coffeesMade++;

        return getStatus();
    }

    public String brewDoubleEspresso() {
        if (waterMl < 100) {
            throw new IllegalStateException("Pas assez d'eau");
        }
        waterMl -= 100;

        if (beansGrams < 14) {
            throw new IllegalStateException("Pas assez de grains");
        }
        beansGrams -= 14;
        coffeesMade++;

        return getStatus();
    }

    public String executeSequence(String commands) {
        for (char cmd : commands.toCharArray()) {
            if (cmd == 'E') brewEspresso();
            if (cmd == 'D') brewDoubleEspresso();
            if (cmd == 'R') {
                refillWater(100);
                addBeans(20);
            }
        }
        return getStatus();
    }
}
