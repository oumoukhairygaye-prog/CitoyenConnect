# 📱 CitoyenConnect

Application mobile Android native de participation citoyenne permettant aux citoyens de signaler des incidents affectant leur cadre de vie (voirie, éclairage public, ordures, inondations, insécurité, etc.) et de suivre en temps réel leur traitement par les services compétents.

---

## Informations sur le projet

- **Projet :** CitoyenConnect
- **Formation :** Master 1 MICDA (P8)
- **Module :** Programmation native d'applications mobiles
- **Année universitaire :** 2025-2026
- **Auteure :** Oumou Khairy Gaye
- **Type de projet :** Individuel
- **Durée :** 15 jours

---

# Table des matières

- Contexte
- Fonctionnalités
- Stack technique
- Architecture
- Structure du projet
- Base de données
- Installation
- Utilisation
- Captures d'écran
- Limites connues
- Améliorations futures
- Documentation complémentaire

---

# Contexte

Dans de nombreuses collectivités territoriales, les citoyens rencontrent quotidiennement divers problèmes affectant leur cadre de vie (routes dégradées, éclairage public défectueux, dépôts d'ordures, inondations, etc.). Les mécanismes actuels de remontée de ces informations sont souvent lents et peu structurés.

**CitoyenConnect** propose une solution mobile permettant de faciliter les échanges entre les citoyens et les services compétents afin d'améliorer la gestion des incidents.

---

# Fonctionnalités

## 👤 Espace Citoyen

- Création de compte
- Connexion sécurisée (Firebase Authentication)
- Signalement d'un incident
    - Description
    - Catégorie
    - Niveau de priorité
    - Photo
    - Géolocalisation automatique
- Consultation de ses signalements
- Suivi du statut
    - Reçu
    - En cours
    - Résolu
    - Clos
- Réception des notifications
- Historique des signalements

---

## 👨‍💼 Espace Administrateur

- Connexion administrateur
- Consultation de tous les incidents
- Modification du statut
- Affectation à un service compétent
- Gestion des catégories
- Tableau de bord statistique
- Carte interactive des incidents

---

## 🚀 Fonctionnalités innovantes

### Mode hors ligne

Les incidents sont enregistrés localement avec **Room** lorsqu'aucune connexion Internet n'est disponible.

La synchronisation est réalisée automatiquement grâce à **WorkManager** dès que la connexion revient.

### Carte interactive

L'administrateur peut visualiser tous les incidents sur une carte grâce à **OpenStreetMap (osmdroid)**.

---

# Stack technique

| Élément | Technologie |
|---------|-------------|
| Langage | Kotlin |
| IDE | Android Studio |
| Architecture | MVVM |
| Interface | Jetpack Compose (Material 3) |
| Base de données | Room |
| API | Retrofit |
| Authentification | Firebase Authentication |
| Notifications | Firebase Cloud Messaging |
| Cartographie | OpenStreetMap (osmdroid) |
| Injection de dépendances | Hilt |
| Synchronisation | WorkManager |
| Navigation | Navigation Compose |
| Images | Coil |

---

# Architecture

L'application suit une architecture **MVVM** composée de quatre couches.

### Présentation (UI)

- Jetpack Compose
- Navigation Compose

### ViewModel

- Gestion des états
- Communication avec les Repository

### Repository

- IncidentRepository
- CategoryRepository

### Données

- Room Database
- Retrofit
- Firebase Authentication

---

# Structure du projet

```
app/
└── src/
    └── main/
        └── java/
            └── com/tonnom/citoyenconnect/
                ├── data/
                │   ├── local/
                │   ├── remote/
                │   ├── repository/
                │   └── SyncWorker.kt
                │
                ├── domain/
                │
                ├── di/
                │
                ├── ui/
                │   ├── auth/
                │   ├── citoyen/
                │   ├── admin/
                │   ├── navigation/
                │   └── theme/
                │
                ├── viewmodel/
                │
                ├── CitoyenConnectApp.kt
                └── MainActivity.kt
```

---

# Base de données

## Table **incidents**

- id
- userId
- description
- category
- priority
- photoPath
- latitude
- longitude
- status
- assignedService
- createdAt
- isSynced

## Table **categories**

- id
- name

---

# Installation

### Prérequis

- Android Studio
- JDK 17
- Firebase
- Android SDK

### Étapes

1. Cloner le dépôt.
2. Ouvrir le projet dans Android Studio.
3. Ajouter le fichier **google-services.json** dans le dossier **app/**.
4. Configurer Firebase Authentication.
5. Créer un compte administrateur.
6. Synchroniser Gradle.
7. Lancer l'application.

---

# Utilisation

À l'ouverture de l'application, deux espaces sont proposés.

### 👤 Espace Citoyen

- Créer un compte
- Se connecter
- Signaler un incident
- Consulter ses signalements

### 👨‍💼 Espace Administrateur

- Se connecter
- Gérer les incidents
- Consulter les statistiques
- Gérer les catégories
- Consulter la carte

---

# Captures d'écran

Les captures d'écran et les maquettes sont disponibles dans le dossier **Documentation**.

---

# Limites connues

- Backend REST non finalisé
- Un seul administrateur
- Notifications distantes non implémentées

---

# Améliorations futures

- Gestion de plusieurs administrateurs
- Synchronisation temps réel
- Tableau de bord plus avancé
- Chat entre citoyens et administration
- Export PDF des statistiques

---

# Documentation complémentaire

- Cahier des charges
- Diagrammes UML
- Diagramme d'architecture
- Maquettes
- Schéma de la base de données
- Rapport technique

---

# Développé par

**Oumou Khairy Gaye**

Master 1 MICDA (P8)

Année universitaire **2025-2026**