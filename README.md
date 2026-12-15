# ProjetJava

## Contexte
Projet réalisé dans le cadre d'un TP d'informatique portant sur la programmation orientée objet en Java et la gestion de version avec Git et GitHub.

## Objectifs
* Mettre en place un dépôt distant sur GitHub et le synchroniser avec un dépôt local via Git Bash.
* Structurer un projet Java simple et évolutif en suivant un historique de commits régulier et explicite.
* Appliquer les bases de la programmation orientée objet (encapsulation, getters/setters, héritage et méthodes métier).

## Fonctionnalités réalisées
* **Classe `Personne`** : gestion du nom et de l'âge, accesseurs (`getNom`, `setNom`, `getAge`, `setAge` avec contrôle de validité), vérification de majorité (`estMajeur`) et affichage des informations (`afficherInfos`).
* **Classe `Etudiant`** : hérite de `Personne`, ajoute l'attribut `filiere`, permet de modifier la filière de manière sécurisée (`changerFiliere`) et affiche le profil étudiant complet (`afficherEtudiant`).
* **Classe `Main`** : scénario de démonstration et de test des instances de `Personne` et d'`Etudiant`.

## Technologies utilisées
* **Java** : langage de programmation orientée objet.
* **Git** : gestion de versions en local et suivi de l'historique des commits.
* **GitHub** : hébergement du dépôt distant (`llouka-hue/ProjetJava`).
* **Git Bash** : terminal en ligne de commande sous Windows.
