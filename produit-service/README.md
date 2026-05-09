# Produit Service

Product Catalog & Inventory — Bounded Context.
Ce service gère le catalogue des produits, les catégories et les niveaux de stock.
L'authentification est déléguée au `portail-service` via **OpenFeign**.

## Prérequis
- Java 17
- Maven 3.9+
- Docker 24+

## Endpoints Principaux

### 1. Créer une catégorie (ADMIN)
```bash
curl -X POST http://localhost:8082/api/categories \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <ADMIN_TOKEN>" \
-d '{"nom": "Electronique"}'
```

### 2. Créer un produit (ADMIN)
```bash
curl -X POST http://localhost:8082/api/produits \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <ADMIN_TOKEN>" \
-d '{
  "nom": "Ordinateur Portable",
  "description": "Puissant et léger",
  "prix": 1200.00,
  "devise": "EUR",
  "stock": 50,
  "categorieId": 1
}'
```

### 3. Rechercher des produits
```bash
curl -X GET http://localhost:8082/api/produits/search?nom=Ordinateur \
-H "Authorization: Bearer <TOKEN>"
```

## Architecture DDD
- `domain` : Aggrégats (Produit, Categorie), VO (Stock, Money, NomProduit), Ports, Services (StockDomainService).
- `application` : Cas d'utilisation, DTOs, Mappers.
- `infrastructure` : JPA, Feign Client (Portail), Sécurité (Stateless JWT via OpenFeign).
- `interfaces` : REST Controllers.

## Lancement

### Local
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5434/produit_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=secret
export PORTAIL_BASE_URL=http://localhost:8080

mvn spring-boot:run
```
