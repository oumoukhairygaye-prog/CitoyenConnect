CitoyenConnect

Application mobile Android native de participation citoyenne permettant aux citoyens de signaler des incidents affectant leur cadre de vie (voirie, éclairage public, ordures, inondations, insécurité, etc.) et de suivre en temps réel leur traitement par les services compétents.

Projet réalisé dans le cadre du Master 1 MICDA (P8) — Programmation native d'applications mobiles — Année universitaire 2025-2026.

Auteure : Oumou Khairy Gaye
Type de projet : individuel
Durée : 15 jours

Table des matières
Contexte
Fonctionnalités
Stack technique
Architecture
Structure du projet
Base de données
Installation
Utilisation
Captures d'écran
Limites connues et améliorations futures
Documentation complémentaire
Contexte

Dans de nombreuses collectivités territoriales, les citoyens sont confrontés à divers problèmes affectant leur cadre de vie, mais les mécanismes de remontée de ces informations restent souvent peu structurés. CitoyenConnect propose une solution numérique pour faciliter les échanges entre citoyens et services compétents, dans une logique de transformation numérique des collectivités.

Fonctionnalités
Espace citoyen
Création de compte et authentification par e-mail / mot de passe (Firebase Authentication)
Signalement d'un incident avec : description libre, catégorie, niveau de priorité, photo prise depuis l'application, géolocalisation automatique
Consultation de l'état d'avancement de ses propres signalements (Reçu, En cours, Résolu, Clos)
Réception de notifications lors d'un changement de statut
Historique personnel de tous les signalements effectués
Espace administrateur
Authentification dédiée et totalement séparée de l'espace citoyen (compte administrateur unique)
Consultation de l'ensemble des incidents remontés par les citoyens
Modification du statut d'un incident
Affectation de chaque incident à un service compétent
Gestion des catégories d'incidents (ajout et suppression)
Statistiques : total d'incidents, répartition par statut, répartition par catégorie
Tableau de bord cartographique affichant la position géographique de chaque incident
Fonctionnalités innovantes
Mode hors ligne avec synchronisation automatique : chaque signalement est d'abord enregistré localement (Room), garantissant son enregistrement même sans connexion. Une tâche planifiée (WorkManager) synchronise automatiquement les signalements en attente dès qu'une connexion est disponible.
Tableau de bord cartographique des incidents : l'espace administrateur intègre une carte interactive (OpenStreetMap via osmdroid) affichant l'ensemble des incidents géolocalisés.
Stack technique
Élément	Technologie
Langage	Kotlin
Environnement	Android Studio
Architecture logicielle	MVVM
Interface utilisateur	Jetpack Compose (Material 3)
Base de données locale	Room
Communication réseau	Retrofit
Authentification	Firebase Authentication
Notifications	Firebase Cloud Messaging / notifications locales
Cartographie	OpenStreetMap (osmdroid)
Injection de dépendances	Hilt
Tâches planifiées	WorkManager
Navigation	Navigation Compose
Chargement d'images	Coil
Architecture

L'application suit une architecture MVVM en 4 couches :

Présentation (UI) : écrans Jetpack Compose et navigation entre eux
ViewModel : expose l'état de chaque écran sous forme de StateFlow et relaie les actions utilisateur
Métier (Repository) : IncidentRepository et CategoryRepository centralisent la logique d'accès aux données
Données : Room pour la persistance locale, Retrofit pour la communication avec l'API distante

Le détail complet est disponible dans le diagramme d'architecture.

Structure du projet

Dossier racine : app/src/main/java/com/tonnom/citoyenconnect/

data/local/entity : IncidentEntity, CategoryEntity
data/local/dao : IncidentDao, CategoryDao
data/local/AppDatabase.kt
data/remote/api : IncidentApiService (Retrofit)
data/remote/dto : IncidentDto
data/repository : IncidentRepository, CategoryRepository
data/SyncWorker.kt : synchronisation en arrière-plan (WorkManager)
data/CitoyenFirebaseMessagingService.kt
data/Mappers.kt
di : DatabaseModule, NetworkModule, FirebaseModule
domain/model : Incident
ui/auth : HomeScreen, LoginScreen, RegisterScreen, AuthViewModel
ui/citoyen : ReportIncidentScreen, IncidentListScreen, PhotoUtils, LocationUtils
ui/admin : AdminLoginScreen, AdminIncidentListScreen, MapDashboardScreen, StatsScreen, CategoryManagementScreen
ui/navigation : NavGraph
ui/theme : thème Material 3
viewmodel : IncidentViewModel, AdminViewModel, CategoryViewModel, StatsViewModel
CitoyenConnectApp.kt
MainActivity.kt
Base de données

La base locale (Room) comprend deux tables principales :

incidents : id, userId, description, category, priority, photoPath, latitude, longitude, status, assignedService, createdAt, isSynced
categories : id, name

Le détail complet est disponible dans le document dédié au schéma de la base de données.

Installation

Prérequis : Android Studio récent, un compte Firebase gratuit, JDK 17.

Cloner le dépôt
Ouvrir le dossier racine du projet dans Android Studio (celui contenant settings.gradle.kts)
Créer un projet Firebase, ajouter une application Android avec le nom de package com.tonnom.citoyenconnect, télécharger google-services.json et le placer dans le dossier app/
Activer l'authentification par e-mail/mot de passe dans Firebase Authentication
Créer manuellement un compte administrateur dans Firebase Authentication
Laisser Android Studio synchroniser Gradle
Créer un émulateur (Pixel 7, API 34 recommandé) et lancer l'application
Utilisation

À l'ouverture de l'application, deux parcours sont proposés :

Espace citoyen : créer un compte ou se connecter, puis signaler un incident ou consulter ses signalements passés
Espace administrateur : se connecter avec le compte administrateur, puis gérer les incidents, la carte, les statistiques et les catégories
Captures d'écran

Voir le document dédié aux maquettes de l'application.

Limites connues et améliorations futures
L'API REST distante (Retrofit) est configurée mais nécessite un backend réel pour une synchronisation complète en production
Un seul compte administrateur est actuellement pris en charge
Les notifications sont déclenchées localement ; une intégration complète avec un serveur FCM distant permettrait de notifier même application fermée
Documentation complémentaire
Cahier des charges
Diagrammes UML (cas d'utilisation, classes, séquence)
Diagramme d'architecture
Maquettes de l'application
Schéma de la base de données
Rapport technique