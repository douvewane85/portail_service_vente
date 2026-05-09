# Vente Service

Sales Management Bounded Context.
Ce service gère le cycle de vie des ventes et délègue l'authentification au `portail-service` via **OpenFeign**.

## Prérequis
- Java 17
- Maven 3.9+
- Docker 24+

## Endpoints Principaux

### 1. Créer une vente
```bash
curl -X POST http://localhost:8081/api/ventes \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <TOKEN>" \
-d '{
  "clientNom": "Jean Dupont",
  "lignes": [
    {
      "produitId": 1,
      "quantite": 2,
      "prixUnitaire": 1500.50,
      "devise": "XOF"
    }
  ]
}'
```

### 2. Confirmer une vente
```bash
curl -X PUT http://localhost:8081/api/ventes/1/confirmer \
-H "Authorization: Bearer <TOKEN>"
```

### 3. Lister les ventes
```bash
curl -X GET http://localhost:8081/api/ventes \
-H "Authorization: Bearer <TOKEN>"
```

## Schéma des couches DDD
- `domain` : Aggrégats (Vente), Entités (LigneVente), VO (Money), Ports, Services métier (calculs). AUCUNE dépendance externe.
- `application` : Cas d'utilisation, DTOs, Mappers vers le domaine.
- `infrastructure` : Entités JPA, Clients Feign, Sécurité (JwtFilter qui appelle portail).
- `interfaces` : REST Controllers.

## Lancement

### Local
Assurez-vous que le `portail-service` tourne sur le port 8080.
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5433/vente_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=secret
export PORTAIL_BASE_URL=http://localhost:8080

mvn spring-boot:run
```

### Docker
Géré par le `docker-compose.yml` à la racine du workspace.
```bash
docker-compose up -d vente-db
docker-compose build vente-service
docker-compose up -d vente-service
```
