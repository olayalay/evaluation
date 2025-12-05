# Gestion des Projets

## Description

Application complète de gestion des projets, employés et tâches utilisant Java, Hibernate et MySQL. Cette solution permet aux entreprises de gérer efficacement leurs projets, d'assigner des tâches aux employés et de suivre les progrès en temps réel.

## Captures d'écran

### 1. Liste des Tâches par Employé

![Tasks by Employee](screenshots/image1.png)
_Vue détaillée des tâches assignées à chaque employé avec leurs projets respectifs et dates associées_

### 2. Projets par Chef de Projet

![Projects by Manager](screenshots/image2.png)
_Affichage complet des projets gérés par chaque chef de projet avec statuts et détails_

### 3. Tâches du Projet

![Project Tasks](screenshots/image3.png)
_Liste complète des tâches pour chaque projet avec leurs dates de début et de fin réelles_

### 4. Tâches par Prix

![Tasks by Price](screenshots/image4.png)
_Vue des tâches filtrées par prix (supérieur à 1000 DH) pour l'analyse budgétaire_

## Technologies Utilisées

- Java 21
- Hibernate 5.6.5
- MySQL 8.0
- Maven
- Lombok (pour la réduction du boilerplate)

## Fonctionnalités Principales

- **Gestion des employés** : Création, modification et suppression des profils employés
- **Gestion des projets** : Administration complète des projets avec dates et chefs de projet
- **Gestion des tâches** : Création et suivi des tâches associées à chaque projet
- **Attribution des tâches** : Assigner les tâches aux employés de manière flexible
- **Suivi des dates** : Gestion des dates de début et de fin pour chaque tâche
- **Gestion des coûts** : Suivi du budget et des coûts des tâches
- **Rapports et statistiques** : Génération de rapports détaillés et statistiques

## Architecture

### Packages

- `ma.projet.classes` : Entités métier (Employe, Projet, Tache, EmployeTache)
- `ma.projet.dao` : Couche d'accès aux données
- `ma.projet.service` : Couche métier pour la logique applicative
- `ma.projet.test` : Classes de test unitaires
- `ma.projet.util` : Utilitaires généraux

### Structure des Entités

- **Employe** : Représente un employé avec ses informations personnelles
- **Projet** : Représente un projet avec chef de projet et dates associées
- **Tache** : Représente une tâche au sein d'un projet
- **EmployeTache** : Table de jointure pour lier employés et tâches

## Configuration

Modifiez le fichier `hibernate.cfg.xml` avec vos paramètres de connexion MySQL avant de lancer l'application.

## Exécution

```bash
mvn clean install
mvn test
mvn exec:java
```
