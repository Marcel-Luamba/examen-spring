# Mini projet Spring Boot — Gestion de tâches avec MySQL

API REST en Spring Boot 3 (Java 17) avec persistance **MySQL** via Spring Data JPA.

## Schéma de la base de données (3 tables)

```
users                    categories
------------            ------------
id (PK)                 id (PK)
username (unique)       name (unique)
email (unique)

tasks
------------------------
id (PK)
title
done
user_id (FK -> users.id)
category_id (FK -> categories.id, nullable)
```

Une tâche appartient à un utilisateur et, optionnellement, à une catégorie.

## Prérequis

- Java 17+
- Maven 3.6+
- **MySQL installé et lancé en local** (pas de Docker requis)

## 1. Créer la base de données

Connecte-toi à MySQL et crée la base (les tables seront créées automatiquement par Hibernate) :

```sql
CREATE DATABASE demo;
```

Exemple avec le client en ligne de commande :

```bash
mysql -u root -p -e "CREATE DATABASE demo;"
```

> Astuce : `spring.datasource.url` contient déjà l'option `createDatabaseIfNotExist=true`,
> donc cette étape peut être sautée si ton utilisateur MySQL a les droits suffisants.

## 2. Configurer les identifiants

Ouvre `src/main/resources/application.properties` et adapte si besoin :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

## 3. Lancer le projet

```bash
mvn spring-boot:run
```

- Les tables `users`, `categories`, `tasks` sont créées automatiquement (`ddl-auto=update`).
- Des données de démonstration sont insérées via `src/main/resources/data.sql`
  (2 utilisateurs, 3 catégories, 4 tâches).

L'application démarre sur `http://localhost:8080`.

## Interface web

Une interface simple (HTML/CSS/JS, sans framework) est servie automatiquement à la racine :

```
http://localhost:8080
```

Elle permet, depuis le navigateur :
- de voir la liste des tâches, cocher/décocher, supprimer
- d'ajouter une tâche (avec utilisateur et catégorie)
- de gérer les utilisateurs et les catégories (onglets en haut)

Elle communique avec l'API REST ci-dessous via `fetch`, donc rien à configurer en plus.

## Endpoints disponibles (API REST, utilisée par l'interface)

### Utilisateurs — `/api/users`
| Méthode | URL             | Description         |
|---------|-----------------|----------------------|
| GET     | /api/users      | Liste les utilisateurs |
| GET     | /api/users/{id} | Un utilisateur      |
| POST    | /api/users      | Crée un utilisateur |
| PUT     | /api/users/{id} | Modifie un utilisateur |
| DELETE  | /api/users/{id} | Supprime un utilisateur |

### Catégories — `/api/categories`
| Méthode | URL                  | Description       |
|---------|----------------------|--------------------|
| GET     | /api/categories      | Liste les catégories |
| GET     | /api/categories/{id} | Une catégorie     |
| POST    | /api/categories      | Crée une catégorie |
| PUT     | /api/categories/{id} | Modifie une catégorie |
| DELETE  | /api/categories/{id} | Supprime une catégorie |

### Tâches — `/api/tasks`
| Méthode | URL                        | Description                  |
|---------|----------------------------|-------------------------------|
| GET     | /api/tasks                 | Liste toutes les tâches      |
| GET     | /api/tasks/{id}             | Une tâche                    |
| GET     | /api/tasks/user/{userId}    | Tâches d'un utilisateur      |
| GET     | /api/tasks/category/{catId} | Tâches d'une catégorie       |
| POST    | /api/tasks                 | Crée une tâche                |
| PUT     | /api/tasks/{id}             | Modifie une tâche             |
| DELETE  | /api/tasks/{id}             | Supprime une tâche            |

### Exemples avec curl

```bash
# Lister les utilisateurs
curl http://localhost:8080/api/users

# Créer un utilisateur
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"username": "charlie", "email": "charlie@example.com"}'

# Créer une catégorie
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Loisirs"}'

# Créer une tâche (userId et categoryId font référence aux ids existants)
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Lire un livre", "done": false, "userId": 1, "categoryId": 2}'

# Tâches d'un utilisateur
curl http://localhost:8080/api/tasks/user/1
```

## Structure du projet

```
demo-spring-mysql/
├── pom.xml
├── README.md
└── src
    ├── main
    │   ├── java/com/example/demo
    │   │   ├── DemoApplication.java
    │   │   ├── controller
    │   │   │   ├── UserController.java
    │   │   │   ├── CategoryController.java
    │   │   │   ├── TaskController.java
    │   │   │   └── TaskRequest.java
    │   │   ├── model
    │   │   │   ├── User.java
    │   │   │   ├── Category.java
    │   │   │   └── Task.java
    │   │   └── repository
    │   │       ├── UserRepository.java
    │   │       ├── CategoryRepository.java
    │   │       └── TaskRepository.java
    │   └── resources
    │       ├── application.properties
    │       └── data.sql
    └── test/java/com/example/demo/DemoApplicationTests.java
```

## Dépannage

- **`Communications link failure`** : MySQL n'est pas démarré, ou le port/URL est incorrect.
- **`Access denied for user`** : mauvais `username`/`password` dans `application.properties`.
- **Les données de demo ne s'insèrent pas** : normal après le premier lancement, elles sont
  protégées par `INSERT IGNORE` + contraintes d'unicité pour éviter les doublons.
