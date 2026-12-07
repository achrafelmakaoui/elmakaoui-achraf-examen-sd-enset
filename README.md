# Examen Systemes Distribues - ENSET

Application bancaire de gestion des beneficiaires et des virements (CQRS, Event Sourcing, Axon, Spring Cloud, React, MCP).

## Modules
- config-service : 8888
- discovery-service : 8761
- gateway-service : 8080
- beneficiary-service : 8081
- transfer-service : 8082
- chat-bot-service : 8083
- bank-web : 5173

## Lancer
```
docker run -d -p 8024:8024 -p 8124:8124 -e AXONIQ_AXONSERVER_STANDALONE=true axoniq/axonserver:latest-jdk-17
mvn clean install
```
Demarrer dans l'ordre : discovery-service, config-service, beneficiary-service, transfer-service, chat-bot-service, gateway-service.

```
cd bank-web
npm install
npm run dev
```

## Docker
```
mvn clean package
docker compose up --build
```
