# livraison-colis
![Build Status](https://img.shields.io/badge/build-passing-brightgreen.svg?branch=master)
![GitHub language count](https://img.shields.io/github/languages/count/doumbe/livraison-colis) 
![GitHub code size in bytes](https://img.shields.io/github/languages/code-size/doumbe/livraison-colis)

## Stack Technique
Une liste non exhaustive des technos utilisées pour le développement de cette application est présentée ci-dessous :
 
![](https://img.shields.io/badge/Java_8-✓-blue.svg)
![](https://img.shields.io/badge/Maven_3-✓-blue.svg)
![](https://img.shields.io/badge/Spring_Boot_2-✓-blue.svg)
![](https://img.shields.io/badge/MongoDB-✓-blue.svg)
![](https://img.shields.io/badge/Junit_5-✓-blue.svg)
![](https://img.shields.io/badge/Model_Mapper-✓-blue.svg)
![](https://img.shields.io/badge/Lombok-✓-blue.svg)
![](https://img.shields.io/badge/Swagger_3.0_/OpenAPI-✓-blue.svg)
![](https://img.shields.io/badge/JaCoCo-✓-blue.svg)
![](https://img.shields.io/badge/SonarLint-✓-blue.svg)
![](https://img.shields.io/badge/MoreUnit-✓-blue.svg)
 
C'est un projet `Maven` avec `Spring Boot` donc basé sur le langage `Java` : 
- `EA` (Entreprise Architect) pour la fourniture des éléments de modélisation/conception des spécifications techniques fournies.
- `Java 8` est la version du langage utilisé et cible pour l'environnement d'exécution ou de production.
- `MongoDB`, configurations pour les accès aux données en base et pour la réalisation de TI (`_Tests d'Intégration_` : système). L'interface `MongoRepository ` pour les concepts ORM et DAO.
- `Lombok` pour générer du code couramment utilisé et faciliter le maintien du code source propre, simplifier l'écriture des classes.
- `JUnit 5` pour l'écriture des codes sources des classes des Tests Unitaires et/ou d'Intégration.
- `SonarLint` intégré dans l'IDE (_STS_) pour `analyser la qualité du code` livré (_bonnes pratiques de développement_).
- `MoreUnit` intégré dans l'IDE (_STS_) pour `taguer` les classes du code source couvertes par des TU (_Tests Unitaires_).
- `JaCoCo` produire/fournir les rapports de couverture du code source par les différents tests réalisés.
- `Model Mapper` pour la conversion des objets : objets persistants vers `DTO` (Data Transfert Object) et vice versa.
- `Swagger` dans sa version `3.0` pour la documentation et Tests des API proposées par le système d'informations.
