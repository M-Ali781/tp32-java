# TP 32 — Microservices Spring Boot

Projet pédagogique Java du TP 32. Cet export contient les sources et les tests Maven des quatre modules. Les configurations CI/CD, de déploiement et d’accès externes restent hors de ce dépôt.

## Modules

| Module | Rôle |
| --- | --- |
| `car` | Consultation des véhicules et association avec leur client |
| `client` | Consultation et enregistrement des clients |
| `gateway` | Application passerelle |
| `server_eureka` | Application de découverte de services |

Les sources métier sont dans `src/main/java` de chaque module. Les tests se trouvent dans `src/test/java`.

## Prérequis

Java 17 et Maven. Vérifier les versions avec `java -version` et `mvn -version`.

## Exécuter les tests

Depuis la racine du dépôt, exécuter les commandes suivantes.

```powershell
mvn -f car/pom.xml test
mvn -f client/pom.xml test
mvn -f gateway/pom.xml test
mvn -f server_eureka/pom.xml test
```

Les tests de contexte utilisent des paramètres locaux dans `src/test/resources`. Les tests unitaires de `CarService` et `ClientService` utilisent des dépendances simulées.

## Résultats observés

Les quatre commandes se sont terminées avec le code 0. Le détail des rapports Surefire est conservé dans [evidence/maven-tests.txt](evidence/maven-tests.txt).

Ces résultats couvrent le démarrage des contextes et les cas unitaires présents. Ils ne démontrent pas le fonctionnement du déploiement distribué ou d’un pipeline CI/CD.
