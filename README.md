# Microservices Architecture — Portail, Vente, Produit

Architecture microservices basée sur **Spring Boot 3**, **Java 17**, **Docker** et une approche **DDD Hexagonale** stricte.

## Structure du Projet
- `/portail-service` : Service central d'authentification (JWT) et de gestion des applications. Port 8080.
- `/vente-service` : Gestion des ventes. Délègue la sécurité au portail. Port 8081.
- `/produit-service` : Catalogue produits et stock. Délègue la sécurité au portail. Port 8082.

## Démarrage Rapide

### 1. Configuration
```bash
cp .env.example .env
# Modifiez le JWT_SECRET dans le fichier .env
```

### 2. Lancement avec Docker
```bash
docker-compose build
docker-compose up -d
```

## Concepts Clés
- **DDD Hexagonal** : Chaque service possède une couche `domain` pure, sans dépendances vers Spring ou JPA.
- **Sécurité Centralisée** : `vente` et `produit` utilisent OpenFeign pour valider les tokens JWT auprès de `portail`.
- **Délégation de Rôles** : Les permissions sont gérées dans le `portail` et propagées dans le contexte de sécurité des autres services.

## Tests
Chaque service contient des tests unitaires métier sans contexte Spring pour garantir la rapidité et l'isolation du domaine.
```bash
mvn test -pl portail-service
mvn test -pl vente-service
mvn test -pl produit-service
```
