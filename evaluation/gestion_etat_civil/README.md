# Gestion de l'État Civil

## Description

Application de gestion de l'état civil permettant de gérer les informations personnelles, les mariages et les relations familiales des citoyens. Cette application utilise Java, Hibernate et une base de données relationnelle pour la persistance des données.

## Capture d'écran

![Résultat d'exécution](image.png)

## Technologies Utilisées

- Java 21
- Hibernate 5.6.5
- MySQL 8.0
- Maven

## Fonctionnalités Principales

- **Gestion des femmes** : Création, modification et suppression des enregistrements des femmes
- **Gestion des hommes** : Gestion complète des enregistrements des hommes
- **Gestion des mariages** : Enregistrement des unions avec les détails (date, nombre d'enfants)
- **Gestion des données personnelles** : Nom, prénom, date de naissance, adresse, numéro de téléphone
- **Requêtes HQL avancées** : Extraction des mariages avec détails pour chaque personne
- **Persistance des données** : Utilisation de Hibernate pour la gestion automatique des entités

## Architecture

### Packages

- `ma.projet.app` : Classe principale de l'application
- `ma.projet.beans` : Entités métier (Personne, Homme, Femme, Mariage)
- `ma.projet.dao` : Interface d'accès aux données
- `ma.projet.service` : Couche métier pour la gestion de la logique applicative
- `ma.projet.util` : Utilitaires (HibernateUtil pour la configuration Hibernate)

### Structure des Entités

- **Personne** : Classe abstraite contenant les propriétés communes (id, nom, prénom, téléphone, adresse, dateNaissance)
- **Homme** : Classe qui hérite de Personne
- **Femme** : Classe qui hérite de Personne
- **Mariage** : Entité associant un homme et une femme avec des détails additionnels

## Configuration

Assurez-vous que la base de données MySQL est configurée correctement dans le fichier `hibernate.cfg.xml` avant de lancer l'application. Les paramètres de connexion doivent être adaptés à votre environnement.

## Exécution

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="ma.projet.app.App"
```
