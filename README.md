# Application de Gestion d'Utilisateurs - Spring Boot + MySQL

##  Objectif

L'objectif de cette application est de gérer des utilisateurs (ajouter, consulter, supprimer) en utilisant le **modèle MVC (Modèle-Vue-Contrôleur)** avec **Spring Boot** et une base de données **MySQL**.

Cette version remplace la version Map par une vraie base de données.

---

## 🛠 Technologies utilisées

- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- MySQL
- Maven
- Lombok (optionnel)

---

## Structure du projet

management-sql/
│
├─ src/main/java/com/example/management/
│ ├─ controller/
│ │ └─ UserController.java
│ ├─ model/
│ │ └─ User.java
│ ├─ repository/
│ │ └─ UserRepository.java
│ ├─ service/
│ │ ├─ UserService.java
│ │ └─ UserServiceImpl.java
│ └─ ManagementApplication.java
│
├─ src/main/resources/
│ └─ application.properties
│
├─ pom.xml
└─ README.md


---

##  Installation et configuration

1. **Cloner le projet** ou copier le dossier `management-sql` sur votre ordinateur.

2. **Créer la base MySQL** :

```sql
CREATE DATABASE managementdb;
Configurer application.properties avec vos identifiants MySQL :

spring.datasource.url=jdbc:mysql://localhost:3306/managementdb?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=          # votre mot de passe MySQL
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

server.port=8080
 Compilation et lancement
Ouvrir un terminal à la racine du projet (pom.xml).

Compiler le projet :

mvn clean install
Lancer l’application :

mvn spring-boot:run
L’application démarre sur le port 8080.

Spring Boot crée automatiquement la table users dans MySQL.

# Utilisation (API REST)
Méthode	URL	Description
POST	/users/add	Ajouter un utilisateur
GET	/users/all	Lister tous les utilisateurs
GET	/users/{id}	Récupérer un utilisateur par ID
DELETE	/users/delete/{id}	Supprimer un utilisateur
Exemple JSON pour POST /users/add :
{
  "name": "Jean Dupont",
  "email": "jean.dupont@example.com"
}
 # Architecture MVC
Modèle (Model) : User.java contient les attributs d’un utilisateur et représente la table MySQL.

Repository : UserRepository.java fournit automatiquement les méthodes CRUD grâce à Spring Data JPA.

Service : UserService et UserServiceImpl contiennent la logique métier (ajout, suppression, récupération).

Contrôleur (Controller) : UserController.java gère les requêtes HTTP et interagit avec le service.

# Remarques
La version MySQL remplace la version Map.

Spring Boot s’occupe de l’implémentation du repository automatiquement.

Les tests peuvent être faits via Postman ou un navigateur.