# ☕ La Machine à Café Hantée — Atelier CQS

> *« Lire ne modifie rien, agir ne répond rien. »*

La machine à café de la promo a un comportement imprévisible : certaines lectures semblent modifier son état, et des commandes échouent en laissant les stocks dans un état incohérent.

Ta mission : **purifier** `src/main/java/coffee/CoffeeMachine.java` en appliquant le principe **CQS (Command-Query Separation)**.

---

## Démarrer

```bash
mvn test
```

Le projet compile, mais **4 tests échouent**.  
⚠️ **Règle :** ne modifie pas `src/test/java/coffee/CoffeeMachineTest.java`.
Les exercices doivent être résolus dans `src/main/java/coffee/CoffeeMachine.java`.

---

## Les 3 exercices

### Exercice 1 · Facile
- **Symptôme :** lire une information plusieurs fois de suite ne renvoie pas toujours la même valeur.
- **Objectif :** faire passer le test du niveau 1.

### Exercice 2 · Moyen
- **Symptôme :** certaines méthodes mélangent action et observation (ou modifient l'état en douce), et les données de la machine sont exposées.
- **Objectif :** appliquer le principe **CQS**, protéger l'état de la machine et faire passer les tests du niveau 2.

### Exercice 3 · Difficile
- **Symptôme :** quand une préparation échoue en cours de route, les stocks sont parfois déjà modifiés à moitié ; de plus, de la logique est dupliquée.
- **Objectif :** garantir qu'aucun état ne soit corrompu en cas d'erreur, nettoyer la duplication et faire passer tous les tests (**5/5 verts**).
