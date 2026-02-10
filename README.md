# Application de gestion des utilisateurs – Spring Boot(version MAP)

Projet réalisé dans le cadre de l’initiation au framework Spring Boot.
Version utilisant une Map comme base de données.

# Introduction

Cette application est une application Java Spring Boot développée selon l’architecture MVC (Modèle – Vue – Contrôleur).
Elle permet de gérer des utilisateurs (ajout, affichage, suppression) en utilisant une Map comme base de données en mémoire.

Cette version est une version d’initiation au framework Spring Boot, avant une future intégration avec une base de données MySQL.

# Architecture MVC

L’architecture MVC permet de séparer les responsabilités de l’application :

Couche	Rôle
Model	Représente les données et la logique métier
Repository	Accès et gestion des données
Service	Traitement métier et règles de gestion
Controller	Point d’entrée de l’application

Structure du projet :

com.example.management
│
├── model
│   └── User.java
│
├── repository
│   ├── UserRepository.java
│   └── UserRepositoryImpl.java
│
├── service
│   ├── UserService.java
│   └── UserServiceImpl.java
│
├── controller
│   └── UserController.java
│
└── ManagementApplication.java

# Description des composants
# Model : User

Rôle :
Le modèle représente les données manipulées par l’application.
Classe : User
Attributs :
Long id : identifiant de l’utilisateur
String name : nom de l’utilisateur
String email : adresse email

Fonctions :
Getters et Setters
Méthode toString() pour l’affichage des informations

Cette classe correspond à une entité métier.

# Repository

Rôle :
Le repository est responsable de l’accès aux données.
Il définit les opérations possibles sans se soucier de l’implémentation.

Interface : UserRepository

Méthodes :
save(User user) : enregistrer un utilisateur
findById(Long id) : rechercher un utilisateur par son id
findAll() : récupérer tous les utilisateurs
delete(Long id) : supprimer un utilisateur

# Rôle de Optional

Optional permet d’indiquer qu’un résultat peut être présent ou absent.
Il évite les erreurs de type NullPointerException et oblige le développeur à gérer le cas où l’objet n’existe pas.

# RepositoryImpl

Rôle :
Implémente concrètement le repository.
Classe : UserRepositoryImpl
Utilise une Map<Long, User> comme base de données en mémoire
La clé représente l’ID de l’utilisateur
La valeur représente l’objet User

 Cette implémentation simule une base de données sans utiliser MySQL.

# Service

Rôle :
Le service contient la logique métier et sert d’intermédiaire entre le contrôleur et le repository.
Interface : UserService
Méthodes :
addUser(User user)
getUser(Long id)
getAllUsers()
deleteUser(Long id)

# ServiceImpl

Rôle :
Implémente les règles métier définies dans le service.
Classe : UserServiceImpl
Appelle les méthodes du repository
Gère la logique applicative
Centralise les traitements métiers

# Controller

Rôle :Le contrôleur est le point d’entrée de l’application.
Classe : UserController
Fonctions :
Ajout d’utilisateurs
Récupération d’un utilisateur
Suppression d’utilisateurs
Affichage des résultats dans la console

Dans cette version, aucune interface graphique n’est utilisée.

# Rôle de Spring Boot dans l’application
Spring Boot facilite :
La configuration automatique de l’application
La gestion des dépendances via Maven
L’injection de dépendances (@Autowired)
La structuration du projet
Annotations principales utilisées :
@SpringBootApplication
@Controller
@Service
@Repository

# Choix de la Map comme base de données
L’utilisation d’une Map permet :
Une prise en main simple
Une exécution rapide
Une meilleure compréhension du fonctionnement du repository

# Limites :
Données non persistantes
Les données sont perdues à l’arrêt de l’application

 # Conclusion
Cette application permet de comprendre :
Le fonctionnement du framework Spring Boot
L’architecture MVC
La séparation des responsabilités
La gestion des données sans base de données réelle
Elle constitue une base solide avant l’implémentation d’une version utilisant MySQL.
