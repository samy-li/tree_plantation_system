# Projet : Système de plantation d'arbres simplifié

## Description

Le Système de **Gestion de Plantation d'Arbres** est une application Java permettant de gérer des associations, des équipes, des membres (volontaires et employés), des arbres et les tâches associées. Ce système offre une interface en ligne de commande pour interagir avec les utilisateurs et est basé sur une architecture orientée objet. Les données sont stockées et mises à jour dans des fichiers .csv.

## Fonctionnalités
## Gestion des Organisations
**Créer une organisation** : Permet de créer une nouvelle organisation avec des informations telles que l'ID, le nom, l'adresse et les informations de contact.
**Afficher les organisations** : Lister toutes les organisations avec leurs informations, telles que le nombre d'équipes, membres et arbres plantés.
## Gestion des Membres
**Ajouter un membre à une organisation** : Ajouter un membre (volontaire ou employé) à une organisation et à une équipe.
**Afficher les informations d'un membre** : Permet de consulter les informations détaillées d'un membre (ID, nom, rôle).
**Afficher les tâches d'un membre** : Lister les tâches assignées à un membre spécifique.
## Gestion des Arbres
**Ajouter un arbre** : Permet d'ajouter un arbre avec des informations comme l'ID, le type, la localisation, et l'état de l'arbre.
**Afficher les arbres**: Lister tous les arbres plantés ou surveillés.
**Mettre à jour l'état d'un arbre**: Signaler l'état d'un arbre (ex. : malade, en bonne santé, etc.).
**Afficher les caractèristiques d'un arbre**: Afficher tous les détails concernant un arbre.
## Gestion des Tâches
**Ajouter une tâche** : Ajouter une tâche spécifique à un arbre (ex. : arrosage, élagage, etc.).
**Afficher les tâches par état**: Lister les tâches à réaliser, en cours ou finalisées par membre, équipe ou organisation.
**Effectuer une tâche** : Permet à un membre d'effectuer une tâche assignée à un arbre.
**Mettre à jour les tâches : Permet à un administrateur système de mettre à jour les tâches (créer, supprimer, assigner...)
## Système d'Authentification
**Authentification par rôle** :Chaque utilisateur peut se connecter via son identifiant, mot de passe et rôle (volontaire, employé, administrateur d'équipe, etc.).
**Gestion des rôles** : En fonction du rôle, l'accès aux fonctionnalités du système est restreint.

## Prérequis
- Système d'exploitation: Windows, MacOS ou Linux
- Java JDK 8 ou plus récente
- Un IDE comme IntelliJ IDEA ou un éditeur de texte comme VS Code(facultatif)

## Installation

1. Clonez le dépôt :
   ```bash
   git clone https://gitlab.info.uqam.ca/limani.samy/mgl7010-projet3.git

2. Naviguez dans le répertoire du projet :
    ```bash
    cd mgl7010-projet3

3. Compilation et éxecution :

 - Option 1: Ouvrez le projet dans un IDE, rendez-vous dans le fichier 'main.java' et cliquez sur l'icône "run".

- Option 2: Compilez le projet manuellement :
    ```bash
    javac src/*.java src/authentication/*.java src/users/*.java src/trees/*.java src/organization/*.java src/db/*.java src/tasks/*.java src/plantingSystem/*.java

- Exécutez l'application :
    ```bash
    cd src
    java Main

4. (Interagissez avec le système selon les instructions à l'écran)

***Note***: Si vous rencontrez des erreurs lors du lancement du programme concernant la lecture impossible des fichiers, merci de mettre des chemins absolus vers ces derniers en paramètre des méthodes de chargement des données dans la méthode "main" de la classe "Main".

## Membres de l'équipe
Réalisé par :
 - Limani, Samy - Code permanent: LIMS85270101
 - Menacer, Sonia - Code permanent: MENS64320100

