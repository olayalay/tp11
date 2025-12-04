# TP11 Spring Data REST - Application Bancaire

Une application Spring Boot démontrant l'utilisation de Spring Data REST pour exposer les référentiels JPA comme services web RESTful pour gérer les comptes bancaires et les clients.

## Table des matières

- [Aperçu](#aperçu)
- [Technologies utilisées](#technologies-utilisées)
- [Structure du projet](#structure-du-projet)
- [Fonctionnalités](#fonctionnalités)
- [Démarrage](#démarrage)
- [Points de terminaison API](#points-de-terminaison-api)
- [Modèle de données](#modèle-de-données)
- [Projections](#projections)
- [Exemples](#exemples)

## Aperçu

Ce projet est une démonstration des capacités de Spring Data REST, implémentant un système bancaire simple avec des clients et des comptes. L'application expose automatiquement les points de terminaison RESTful pour les opérations CRUD sans écrire de classes contrôleur.

## Technologies utilisées

- **Spring Boot 3.5.7** - Framework principal
- **Spring Data JPA** - Persistance des données
- **Spring Data REST** - Exposition API RESTful
- **Base de données H2** - Base de données en mémoire (par défaut)
- **Lombok** - Réduire le code passe-plat
- **Maven** - Gestion des dépendances et outil de compilation

## Structure du projet

```
tp11-spring-data-rest/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ma/project/spring/
│   │   │       ├── Tp11SpringDataRestApplication.java  # Classe principale de l'application
│   │   │       ├── Entity/
│   │   │       │   ├── Client.java                     # Entité Client
│   │   │       │   ├── Compte.java                     # Entité Compte
│   │   │       │   ├── TypeCompte.java                 # Énumération du type de compte
│   │   │       │   ├── CompteProjection1.java          # Projection Solde
│   │   │       │   └── CompteProjection2.java          # Projection Mobile
│   │   │       └── Repository/
│   │   │           ├── ClientRepository.java           # Référentiel Client
│   │   │           └── CompteRepository.java           # Référentiel Compte
│   │   └── resources/
│   │       └── application.properties                  # Configuration de l'application
│   └── test/
│       └── java/
│           └── ma/project/spring/
│               └── Tp11SpringDataRestApplicationTests.java
├── pom.xml                                             # Configuration Maven
└── README.md                                           # Ce fichier
```

## Fonctionnalités

- **Génération automatique de l'API REST** - Spring Data REST crée automatiquement les points de terminaison
- **Gestion des clients** - Créer, lire, mettre à jour et supprimer les clients
- **Gestion des comptes** - Gérer les comptes bancaires avec différents types
- **Requêtes personnalisées** - Rechercher les comptes par type
- **Projections** - Plusieurs représentations de vue des données
- **Relations de données** - Relation un-à-plusieurs entre clients et comptes
- **Chargement des données d'exemple** - Initialisation automatique avec des données de test

## Démarrage

### Prérequis

- Java 17 ou supérieur
- Maven 3.6+

### Installation et exécution

1. **Clonez ou téléchargez le projet**

2. **Naviguez vers le répertoire du projet**
   ```powershell
   cd c:\Users\Administrator\Desktop\tp11\tp11-spring-data-rest
   ```

3. **Compilez le projet**
   ```powershell
   .\mvnw clean install
   ```

4. **Exécutez l'application**
   ```powershell
   .\mvnw spring-boot:run
   ```

5. **Accédez à l'application**
   - L'application démarrera sur `http://localhost:8080`
   - Accédez à la racine de l'API: `http://localhost:8080/`

## Points de terminaison API

### Points de terminaison des clients

| Méthode | Point de terminaison | Description |
|---------|---------------------|-------------|
| GET | `/clients` | Récupérer tous les clients |
| GET | `/clients/{id}` | Récupérer un client spécifique par ID |
| POST | `/clients` | Créer un nouveau client |
| PUT | `/clients/{id}` | Mettre à jour un client |
| PATCH | `/clients/{id}` | Mise à jour partielle d'un client |
| DELETE | `/clients/{id}` | Supprimer un client |

### Points de terminaison des comptes

| Méthode | Point de terminaison | Description |
|---------|---------------------|-------------|
| GET | `/comptes` | Récupérer tous les comptes |
| GET | `/comptes/{id}` | Récupérer un compte spécifique par ID |
| POST | `/comptes` | Créer un nouveau compte |
| PUT | `/comptes/{id}` | Mettre à jour un compte |
| PATCH | `/comptes/{id}` | Mise à jour partielle d'un compte |
| DELETE | `/comptes/{id}` | Supprimer un compte |
| GET | `/comptes/search/byType?t=COURANT` | Rechercher les comptes courants |
| GET | `/comptes/search/byType?t=EPARGNE` | Rechercher les comptes d'épargne |

## Modèle de données

### Entité Client

Représente un client bancaire avec les champs suivants:

- `id` (Long) - Identifiant unique (généré automatiquement)
- `nom` (String) - Nom du client
- `email` (String) - Adresse e-mail du client
- `comptes` (List<Compte>) - Liste des comptes du client

### Entité Compte

Représente un compte bancaire avec les champs suivants:

- `id` (Long) - Identifiant unique (généré automatiquement)
- `solde` (double) - Solde du compte
- `dateCreation` (Date) - Date de création du compte
- `type` (TypeCompte) - Type de compte (COURANT ou EPARGNE)
- `client` (Client) - Propriétaire du compte

### Énumération TypeCompte

- `COURANT` - Compte courant (compte de transaction)
- `EPARGNE` - Compte d'épargne

## Projections

### Projection 1: Solde (Équilibre)

Affiche uniquement le solde du compte.

**Utilisation:** `GET /comptes?projection=solde`

### Projection 2: Mobile

Affiche le solde et le type de compte (optimisé pour les applications mobiles).

**Utilisation:** `GET /comptes?projection=mobile`

## Exemples

### Récupérer tous les comptes

```
GET http://localhost:8080/comptes
```

### Récupérer un compte par ID

```
GET http://localhost:8080/comptes/1
```

### Créer un nouveau client

```
POST http://localhost:8080/clients
Content-Type: application/json

{
  "nom": "Jean Dupont",
  "email": "jean.dupont@example.com"
}
```

### Rechercher les comptes par type

```
GET http://localhost:8080/comptes/search/byType?t=EPARGNE
```

### Récupérer les comptes avec projection solde

```
GET http://localhost:8080/comptes?projection=solde
```

### Créer un nouveau compte

```
POST http://localhost:8080/comptes
Content-Type: application/json

{
  "solde": 5000.0,
  "dateCreation": "2025-12-04",
  "type": "COURANT",
  "client": "http://localhost:8080/clients/1"
}
```

### Mettre à jour un compte

```
PUT http://localhost:8080/comptes/1
Content-Type: application/json

{
  "solde": 7500.0,
  "dateCreation": "2025-12-04",
  "type": "EPARGNE",
  "client": "http://localhost:8080/clients/1"
}
```

## Configuration

L'application utilise la configuration Spring Boot par défaut. Vous pouvez personnaliser les paramètres dans `src/main/resources/application.properties`:

```properties
# Port du serveur (par défaut: 8080)
server.port=8080

# Configuration de la base de données
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop

# Activer la console H2 (optionnel)
spring.h2.console.enabled=true
```

## Données d'exemple

L'application charge automatiquement des données d'exemple au démarrage:

- **Client 1:** Amal (amal@gmail.com)
  - Compte d'épargne avec solde aléatoire
  - Compte courant avec solde aléatoire

- **Client 2:** ALI (ali@gmail.com)
  - Compte d'épargne avec solde aléatoire

## Tests

Exécutez les tests en utilisant Maven:

```powershell
.\mvnw test
```

## Construit avec

- Spring Boot
- Spring Data JPA
- Spring Data REST
- Maven
- Lombok

## Auteur

MA Project

## Version

2.0 - Décembre 2025

## Licence

Ceci est un projet de formation (TP11) à des fins éducatives.
