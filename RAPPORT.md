# Rapport — TP Jenkins MultiBranch Pipeline

**Étudiant :** EL BAGHDADI Ahmed Abderrahman
**Encadrant :** M. Kouissi Mohamed
**Date :** décembre 2026

---

## 1. Introduction

Dans un projet réel, plusieurs développeurs travaillent en parallèle sur différentes **branches Git** : une branche stable (`main`), une branche d'intégration (`develop`) et des branches de fonctionnalités (`feature/...`). Chaque branche doit être compilée et testée automatiquement.

Le **Multibranch Pipeline** de Jenkins répond à ce besoin : il scanne le dépôt, détecte toutes les branches qui contiennent un `Jenkinsfile` et crée automatiquement un pipeline pour chacune. Quand une branche est ajoutée ou supprimée, Jenkins met à jour la liste tout seul.

## 2. Pipeline simple ou multibranche

| Pipeline simple | Multibranch Pipeline |
|---|---|
| Un job = une seule branche | Un job = toutes les branches du dépôt |
| Branche configurée à la main | Branches découvertes automatiquement |
| Même traitement pour tout | Traitement adapté à chaque branche (`when { branch }`) |
| Pas de variable de branche | Variable `BRANCH_NAME` disponible |

## 3. Projet réalisé

Le projet est une application Java/Maven (calculatrice) testée avec JUnit 5. Le dépôt contient trois branches :

- **`main`** : version stable, déployée en « production » ;
- **`develop`** : branche d'intégration, déployée en « staging » ;
- **`feature/convertisseur`** : nouvelle fonctionnalité (classe `Convertisseur` pour convertir des températures, avec 2 tests unitaires supplémentaires).

## 4. Description du Jenkinsfile

| Élément | Rôle |
|---|---|
| `agent any` | Exécution sur n'importe quel agent |
| `tools` | JDK 17 et Maven configurés dans Jenkins |
| `options` | Horodatage, pas de builds simultanés, 10 builds conservés, timeout |
| Stage **Info branche** | Affiche la branche (`BRANCH_NAME`) et le numéro de build |
| Stage **Build** | `mvn clean compile` |
| Stage **Test** | `mvn test` + publication des résultats JUnit |
| Stage **Package** | Seulement sur `main` et `develop` : création et archivage du JAR |
| Stage **Deploy Staging** | Seulement sur `develop` : déploiement simulé (exécution du JAR) |
| Stage **Deploy Production** | Seulement sur `main` : déploiement simulé (exécution du JAR) |
| `post` | Message de succès ou d'échec avec le nom de la branche |

Dans un Multibranch Pipeline, l'étape de récupération du code (`checkout scm`) est faite automatiquement pour la branche concernée (étape *Declarative: Checkout SCM*).

## 5. Mise en œuvre

1. Création du projet Maven et du `Jenkinsfile` sur la branche `main`.
2. Création de la branche `develop` à partir de `main`.
3. Création de la branche `feature/convertisseur` et ajout de la classe `Convertisseur` et de ses tests.
4. Dans Jenkins : **Nouvel item > Multibranch Pipeline**, source **Git** avec l'URL du dépôt GitHub.
5. Jenkins scanne le dépôt, découvre les 3 branches et lance un build pour chacune.

## 6. Résultats

- Les 3 branches sont détectées automatiquement par Jenkins.
- **`main`** : Build, Test, Package et **Deploy Production** exécutés ; Deploy Staging ignoré.
- **`develop`** : Build, Test, Package et **Deploy Staging** exécutés ; Deploy Production ignoré.
- **`feature/convertisseur`** : seulement Build et Test (7 tests réussis : 5 de la calculatrice + 2 du convertisseur) ; Package et déploiements ignorés.

Les captures sont présentées dans le [README.md](README.md#8-captures-dexécution).

## 7. Difficultés rencontrées

- **Version de Java** : la version récente de Jenkins exige Java 21 pour fonctionner, alors que le projet est compilé en Java 17. Jenkins a donc été lancé avec un JDK 21, et le projet garde `release 17`.
- **Noms de branches** : la condition `branch 'main'` doit correspondre exactement au nom de la branche sur GitHub (`main` et non `master`).
- **Windows** : utilisation de `isUnix()` pour choisir entre `sh` et `bat`.

## 8. Conclusion

Le Multibranch Pipeline automatise l'intégration continue de toutes les branches d'un projet avec un seul job et un seul `Jenkinsfile`. Chaque branche reçoit le traitement qui lui convient : les branches de fonctionnalités sont seulement compilées et testées, tandis que `develop` et `main` sont aussi empaquetées et déployées dans leur environnement.

Pistes d'amélioration :
- déclencher le scan automatiquement grâce à un **webhook GitHub** ;
- construire aussi les **Pull Requests** ;
- ajouter une validation manuelle (`input`) avant le déploiement en production.
