# Documentation Globale du Projet Microservices

## 1. Introduction
Ce projet est une démonstration d'architecture microservices moderne utilisant Spring Boot 3 et Java 17. Il met en œuvre les concepts de **Domain-Driven Design (DDD)** et d'**Architecture Hexagonale**.

## 2. Architecture Technique

### 2.1 Services
| Service | Port | Base de Données | Description |
| :--- | :--- | :--- | :--- |
| **Portail** | 8080 | `portail_db` | Authentification JWT, RBAC, Gestion des accès |
| **Vente** | 8081 | `vente_db` | Gestion des transactions et commandes |
| **Produit** | 8082 | `produit_db` | Catalogue produits et inventaire |

### 2.2 Sécurité Centralisée
La sécurité repose sur la délégation. Aucun microservice (hors Portail) ne stocke de secrets JWT. Ils interrogent tous le Portail via **OpenFeign** pour valider l'intégrité et les droits d'un token.

## 3. Guide de Démarrage

### Prérequis
- Docker & Docker Compose
- Java 17 (pour le développement local)

### Lancement
1. Configurer le fichier `.env` (JWT_SECRET, DB_PASS).
2. Exécuter `docker-compose up -d --build`.

## 4. Endpoints API

### Authentification (Portail)
- `POST /api/auth/register` : Créer un compte.
- `POST /api/auth/login` : Obtenir un JWT.
- `GET /api/auth/validate` : Valider un token (Interne).

### Catalogue (Produit)
- `GET /api/produits` : Liste des produits.
- `POST /api/produits` : Création (Admin uniquement).
- `GET /api/categories` : Liste des catégories.

### Ventes (Vente)
- `POST /api/ventes` : Créer un brouillon de vente.
- `PUT /api/ventes/{id}/confirmer` : Valider une vente.

## 5. Maintenance et Tests
Chaque service possède ses propres tests unitaires dans `src/test`.
Pour lancer les tests de tous les services :
```bash
mvn test
```

## 6. Stack Technique & Technologies

Le projet s'appuie sur des technologies modernes et robustes pour garantir performance, sécurité et maintenabilité.

### 6.1 Backend Core
- **Java 17 (LTS)** : Version de référence offrant les `records`, `sealed classes` et une performance accrue.
- **Spring Boot 3.2.5** : Framework principal pour le développement rapide de microservices.
- **Spring Security 6** : Gestion de la sécurité, des filtres JWT et de la protection contre les vulnérabilités (CSRF, XSS).

### 6.2 Communication & Intégration
- **Spring Cloud OpenFeign** : Client HTTP déclaratif qui simplifie l'écriture des clients de services REST.
    - **Usage dans le projet** : Il permet au `vente-service` et au `produit-service` d'appeler l'API de validation du `portail-service` de manière transparente, comme s'il s'agissait d'un service local.
    - **Gestion de la Sécurité** : Nous utilisons des `RequestInterceptor` Feign pour propager automatiquement le header `Authorization` entre les services.
    - **Robustesse** : Intégration d'un `ErrorDecoder` personnalisé pour transformer les erreurs HTTP distantes (401, 403) en exceptions métier locales.
- **Jackson** : Sérialisation/Désérialisation JSON performante.

### 6.3 Persistance des données
- **PostgreSQL 15** : Système de gestion de base de données relationnelle puissant et fiable.
- **Spring Data JPA** : Abstraction de la couche de données pour simplifier les opérations CRUD.
- **Hibernate 6** : Implémentation de JPA utilisée pour le mapping Objet-Relationnel.

### 6.4 Outils de Développement & Mapping
- **MapStruct 1.5** : Générateur de code pour le mapping entre entités JPA, objets de domaine et DTOs, garantissant une séparation nette des couches.
- **Lombok** : Bibliothèque pour réduire le code "boilerplate" (Getters, Setters, Builders) dans les couches infrastructure.
- **Maven** : Gestionnaire de dépendances et outil de build.

### 6.5 Infrastructure & DevOps
- **Docker** : Conteneurisation des services pour une isolation parfaite.
- **Docker Compose** : Orchestration multi-conteneurs (3 services + 3 bases de données).
- **Multi-stage Builds** : Technique Docker permettant de séparer l'environnement de compilation de l'environnement d'exécution.
    - **Étape 1 (Builder)** : Utilisation d'une image `Maven + JDK` pour compiler le code et générer le JAR. Cette étape inclut toutes les dépendances et outils de build, rendant l'image temporairement lourde.
    - **Étape 2 (Runtime)** : Utilisation d'une image `JRE` (Java Runtime Environment) épurée. On ne copie que le fichier `.jar` final depuis l'étape précédente.
    - **Bénéfices** : Réduction drastique de la taille des images finales (environ -60%), amélioration de la sécurité (pas de compilateur ni de sources en production) et accélération des déploiements.

### 6.6 Qualité & Tests
- **JUnit 5** : Framework de test standard.
- **Mockito** : Mocking d'objets pour les tests unitaires des cas d'utilisation et des services domaine.
- **ProblemDetail (RFC 7807)** : Standardisation des réponses d'erreurs API.

### 6.7 Documentation & Outils API
- **Swagger / OpenAPI 3** : Génération automatique de la documentation interactive des endpoints (disponible sur chaque service via `/swagger-ui.html`).
- **REST Client (.http)** : Utilisation de fichiers de tests scriptables à la racine du projet (`test.api.http`) pour simuler des scénarios complets sans outil externe.
- **Spring Boot Actuator** : Monitoring de l'état de santé (`/health`) et des métriques des services.

## 7. Flux Détaillés (Diagrammes de Séquence)

### 7.1 Authentification & Login (Portail)
![Flux de Connexion](docs/images/login_flow.png)

```mermaid
sequenceDiagram
    participant User as Utilisateur
    participant API as AuthController
    participant UC as LoginUseCase
    participant DS as AuthDomainService
    participant JWT as JwtUtil
    
    User->>API: POST /api/auth/login
    API->>UC: execute(LoginRequest)
    UC->>DS: authentifier(username, password)
    DS-->>UC: User Aggregate (ID, Roles)
    UC->>JWT: generateToken(User)
    JWT-->>UC: Access + Refresh Tokens
    UC-->>API: LoginResponse
    API-->>User: 200 OK (JWT)
```

### 7.2 Enregistrement Utilisateur (Portail)
![Flux d'Enregistrement](docs/images/register_flow.png)

```mermaid
sequenceDiagram
    participant User as Utilisateur
    participant API as AuthController
    participant UC as RegisterUserUseCase
    participant Repo as UserRepository
    participant DB as PostgreSQL
    
    User->>API: POST /api/auth/register
    API->>UC: execute(RegisterRequest)
    UC->>Repo: save(New User)
    Repo->>DB: INSERT INTO users/roles
    DB-->>Repo: Success
    Repo-->>UC: User Aggregate
    UC-->>API: UserResponse
    API-->>User: 200 OK
```

### 7.3 Création de Produit (Produit Service + Portail)
![Délégation de Sécurité](docs/images/auth_delegation.png)

*Ce flux illustre la délégation de sécurité via OpenFeign.*

```mermaid
sequenceDiagram
    participant User as Admin
    participant PC as ProduitController
    participant Filter as JwtAuthFilter
    participant Feign as OpenFeign (PortailClient)
    participant Portail as Portail Service
    participant UC as CreerProduitUseCase
    
    User->>PC: POST /api/produits (Bearer JWT)
    PC->>Filter: Interception
    Filter->>Feign: validateToken(JWT)
    Feign->>Portail: GET /api/auth/validate
    Portail-->>Feign: ValidationResponse (Valid: true, Role: ADMIN)
    Feign-->>Filter: Result
    Filter->>Filter: ContextHolder.set(ADMIN)
    Filter->>PC: Authorized
    PC->>UC: execute(ProduitRequest)
    UC-->>PC: ProduitResponse
    PC-->>User: 201 Created
```

### 7.4 Cycle de Vente (Vente Service)
![Cycle de Vente](docs/images/sales_flow.png)

```mermaid
sequenceDiagram
    participant User as Client
    participant VC as VenteController
    participant UC as CreerVenteUseCase
    participant DS as VenteDomainService
    participant Repo as VenteRepository
    
    User->>VC: POST /api/ventes (Brouillon)
    VC->>UC: execute(VenteRequest)
    UC->>DS: calculerMontant(Lignes)
    DS-->>UC: Montant Total
    UC->>Repo: save(Vente)
    Repo-->>UC: Vente (ID: 1, Statut: BROUILLON)
    UC-->>VC: VenteResponse
    
    User->>VC: PUT /api/ventes/1/confirmer
    VC->>VC: (Validation Token via Portail)
    VC->>Repo: findById(1)
    Repo-->>VC: Vente
    VC->>VC: Transition Statut (CONFIRMEE)
    VC->>Repo: save(Vente)
    VC-->>User: 200 OK
```

---
*Documentation générée par Antigravity - Expert Spring Boot.*
