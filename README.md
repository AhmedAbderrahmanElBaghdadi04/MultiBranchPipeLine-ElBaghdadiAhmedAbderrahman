# MultiBranchPipeLine-ElBaghdadiAhmedAbderrahman — TP Jenkins MultiBranch Pipeline

**Étudiant :** EL BAGHDADI Ahmed Abderrahman
**Encadrant :** M. Kouissi Mohamed
**Module :** Intégration continue / DevOps

## 1. Objectif

Mettre en place un **pipeline multibranche** avec Jenkins : Jenkins détecte automatiquement toutes les branches du dépôt GitHub qui contiennent un `Jenkinsfile` et crée un pipeline pour chacune d'elles. Le comportement du pipeline change selon la branche (build, tests, packaging, déploiement).

## 2. Technologies

| Outil | Rôle |
|---|---|
| Java 17 | Langage du projet |
| Maven 3 | Build et gestion des dépendances |
| JUnit 5 | Tests unitaires |
| Git / GitHub | Gestion de version, branches |
| Jenkins (Multibranch Pipeline) | Intégration continue par branche |

## 3. Branches du dépôt

| Branche | Rôle | Étapes exécutées |
|---|---|---|
| `main` | Version stable (production) | Build → Test → Package → **Deploy Production** |
| `develop` | Intégration (pré-production) | Build → Test → Package → **Deploy Staging** |
| `feature/convertisseur` | Nouvelle fonctionnalité (classe `Convertisseur`) | Build → Test |

## 4. Structure du projet

```
MultiBranchPipeLine-ElBaghdadiAhmedAbderrahman/
├── Jenkinsfile                 # Pipeline multibranche
├── pom.xml                     # Configuration Maven
├── README.md
├── RAPPORT.md                  # Rapport du TP
├── captures/                   # Captures d'exécution
└── src/
    ├── main/java/com/tp/pipeline/
    │   ├── App.java
    │   ├── Calculatrice.java
    │   └── Convertisseur.java      # (branche feature/convertisseur)
    └── test/java/com/tp/pipeline/
        ├── CalculatriceTest.java
        └── ConvertisseurTest.java  # (branche feature/convertisseur)
```

## 5. Compilation locale

```bash
mvn clean package
java -jar target/tp-multibranch-1.0.0.jar
```

## 6. Le Jenkinsfile

Le même `Jenkinsfile` est présent sur toutes les branches. Les conditions `when { branch ... }` décident des étapes à exécuter :

| Étape | Condition |
|---|---|
| Info branche | toujours (affiche `BRANCH_NAME`) |
| Build | toujours |
| Test | toujours (+ publication JUnit) |
| Package | `main` ou `develop` (+ archivage du JAR) |
| Deploy Staging | `develop` uniquement |
| Deploy Production | `main` uniquement |

## 7. Configuration de Jenkins

1. **Administrer Jenkins > Tools** : JDK nommé `JDK17`, Maven nommé `Maven3`.
2. **Nouvel item > Multibranch Pipeline** nommé `MultiBranchPipeLine`.
3. **Branch Sources > Add source > Git** : URL du dépôt GitHub.
4. **Build Configuration** : *by Jenkinsfile*, Script Path `Jenkinsfile`.
5. **Enregistrer** : Jenkins scanne le dépôt et lance un build pour chaque branche.

## 8. Captures d'exécution

### 8.1 Branches détectées par le Multibranch Pipeline
![Branches](captures/01-branches.png)

### 8.2 Branche `main` : Stage View (Deploy Production)
![main](captures/02-main.png)

### 8.3 Branche `develop` : Stage View (Deploy Staging)
![develop](captures/03-develop.png)

### 8.4 Branche `feature/convertisseur` : Stage View (Build + Test)
![feature](captures/04-feature.png)

### 8.5 Sortie console de la branche `main`
![Console main](captures/05-console-main.png)

## 9. Rapport

Voir [RAPPORT.md](RAPPORT.md).
