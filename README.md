# TP 32 — Microservices Java

Sources Spring Boot des modules car, client, gateway et server_eureka. Les tests de démarrage utilisent des paramètres locaux de test. La configuration de déploiement et les accès externes sont hors de cet export.

## Prérequis

Java 17 et Maven.

## Tests

Depuis la racine du dépôt, exécuter chaque suite séparément.

```powershell
mvn -f car/pom.xml test
mvn -f client/pom.xml test
mvn -f gateway/pom.xml test
mvn -f server_eureka/pom.xml test
```

Les tests de contexte ne valident pas le déploiement distribué.
