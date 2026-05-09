# Portail Service

Identity and Access Management Bounded Context.

## Prérequis
- Java 17
- Maven 3.9+
- Docker 24+

## Endpoints Principaux

### 1. Inscription
```bash
curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{"username":"john","email":"john@test.com","password":"password123"}'
```

### 2. Connexion
```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"admin123"}'
```

### 3. Validation Token (utilisé par Feign)
```bash
curl -X GET http://localhost:8080/api/auth/validate \
-H "Authorization: Bearer <TOKEN>"
```

### 4. Récupérer les apps d'un user
```bash
curl -X GET http://localhost:8080/api/users/1/apps \
-H "Authorization: Bearer <TOKEN>"
```

## Lancement

### Local
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/portail_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=secret
export JWT_SECRET=une-cle-secrete-aleatoire-minimum-256-bits-pour-le-dev
export JWT_EXPIRATION=86400000

mvn spring-boot:run
```

### Docker
```bash
docker-compose up -d portail-db
docker-compose build portail-service
docker-compose up -d portail-service
```
