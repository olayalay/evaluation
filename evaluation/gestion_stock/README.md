# Gestion de Stock

## Description

Application de gestion de stock sophistiquée avec Java et Hibernate. Cette solution permet aux entreprises de gérer efficacement leurs inventaires, catégories de produits et commandes avec une persistance de données fiable via une base de données relationnelle.

## Capture d'écran

### Résultat d'exécution

![Résultat d'exécution](image.png)

## Technologies Utilisées

- Java 21
- Hibernate 5.6.5
- MySQL 8.0
- Maven

## Fonctionnalités Principales

- **Gestion des catégories** : Création et maintenance des catégories de produits
- **Gestion des produits** : Gestion complète du catalogue de produits avec références et prix
- **Gestion des commandes** : Traitement et suivi des commandes clients
- **Affichage par catégorie** : Visualisation des produits organisés par catégorie
- **Filtrage par prix** : Recherche et affichage des produits avec prix supérieur à seuil défini (100 DH)
- **Gestion des stocks** : Suivi des quantités en stock
- **Persistance des données** : Utilisation de Hibernate pour la sauvegarde automatique

## Architecture

### Packages

- `ma.projet.classes` : Entités métier (Categorie, Produit, Commande)
- `ma.projet.dao` : Couche d'accès aux données
- `ma.projet.service` : Couche métier pour la gestion de la logique applicative
- `ma.projet.test` : Classes de test unitaires
- `ma.projet.util` : Utilitaires (HibernateUtil, etc.)

### Structure des Entités

- **Categorie** : Représente une catégorie de produits
- **Produit** : Représente un produit avec ses propriétés (nom, prix, quantité, catégorie)
- **Commande** : Représente une commande de produits

## Configuration

Configurez votre base de données MySQL dans le fichier `hibernate.cfg.xml` situé dans `src/main/resources/` avant de lancer l'application.

## Exécution

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="ma.projet.app.App"
```

## Notes

L'application utilise HQL (Hibernate Query Language) pour des requêtes sophistiquées, notamment pour filtrer les produits par prix et afficher les statistiques par catégorie.
