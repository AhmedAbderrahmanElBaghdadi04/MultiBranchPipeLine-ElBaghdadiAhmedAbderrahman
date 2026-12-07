// Jenkinsfile - TP Jenkins MultiBranch Pipeline
// Le même Jenkinsfile est présent sur chaque branche.
// Le comportement change selon la branche grâce aux conditions "when { branch ... }" :
//   - feature/* : Build + Test
//   - develop   : Build + Test + Package + Deploy Staging
//   - main      : Build + Test + Package + Deploy Production

def runCmd(String cmd) {
    if (isUnix()) {
        sh cmd
    } else {
        bat cmd
    }
}

pipeline {
    agent any

    // Noms à configurer dans : Administrer Jenkins > Tools
    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    options {
        timestamps()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 15, unit: 'MINUTES')
    }

    environment {
        APP_NAME = 'tp-multibranch'
        APP_VERSION = '1.0.0'
    }

    stages {
        stage('Info branche') {
            steps {
                echo "Branche analysée : ${env.BRANCH_NAME}"
                echo "Build numéro     : ${env.BUILD_NUMBER}"
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet...'
                runCmd 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Exécution des tests unitaires...'
                runCmd 'mvn -B test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            when {
                anyOf {
                    branch 'main'
                    branch 'develop'
                }
            }
            steps {
                echo 'Création du fichier JAR...'
                runCmd 'mvn -B package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Deploy Staging') {
            when {
                branch 'develop'
            }
            steps {
                echo 'Déploiement (simulé) sur l\'environnement de STAGING...'
                runCmd "java -jar target/${APP_NAME}-${APP_VERSION}.jar"
            }
        }

        stage('Deploy Production') {
            when {
                branch 'main'
            }
            steps {
                echo 'Déploiement (simulé) sur l\'environnement de PRODUCTION...'
                runCmd "java -jar target/${APP_NAME}-${APP_VERSION}.jar"
            }
        }
    }

    post {
        success {
            echo "Pipeline de la branche ${env.BRANCH_NAME} terminé avec SUCCÈS."
        }
        failure {
            echo "Le pipeline de la branche ${env.BRANCH_NAME} a ÉCHOUÉ."
        }
    }
}
