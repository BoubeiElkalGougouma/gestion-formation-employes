# Gestion de la Formation des Employés 

Ce projet est une API REST développée avec **Spring Boot**, conçue pour automatiser et gérer le processus de formation au sein d'une entreprise. L'application permet de gérer les employés, les catalogues de formations, les sessions associées, ainsi que le cycle de vie des demandes d'inscription.

L'objectif principal de ce dépôt est de démontrer la mise en œuvre d'une architecture backend moderne, intégrant une base de données relationnelle conteneurisée et le respect des patterns de conception orientés objet (UML).

---

## 🛠 Stack Technique

* **Backend :** Java 21 / Spring Boot 3.x
* **Persistance :** Spring Data JPA / Hibernate 6.x
* **Base de données :** PostgreSQL
* **Conteneurisation :** Docker / Docker Compose
* **Gestionnaire de dépendances :** Maven

---

## 🗺️ Modèle de Données & Architecture (UML)

L'implémentation est basée sur le diagramme de classes officiel du projet. Elle met en œuvre plusieurs types de relations complexes gérées par JPA :
* **Héritage (Inheritance) :** `Responsable_formation` hérite de la classe `Employé`.
* **Relation Many-to-Many avec attributs :** La table d'association `Inscription` lie un `Employé` à une `Session` avec une date spécifique.
* **Relations One-to-Many / Many-to-One :** Entre `Formation` et `Session`, ainsi qu'entre `Organisme` et `Formation`.

---

## Démarrage Rapide

### Prérequis
Avoir installé **Docker Engine**, **Docker Compose** et un **JDK 21** (ou supérieur).

### 1. Lancer la base de données PostgreSQL (Docker)
Le projet utilise Docker Compose pour isoler et configurer instantanément l'instance PostgreSQL sur un port dédié afin d'éviter tout conflit local.

Depuis la racine du projet, exécutez :
```bash
docker compose up -d