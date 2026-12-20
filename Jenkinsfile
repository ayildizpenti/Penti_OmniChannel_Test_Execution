pipeline {
    agent any

    stages {
        stage('GitHub Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Java Kontrol') {
            steps {
                bat 'java -version'
            }
        }

        stage('Maven Kontrol') {
            steps {
                bat 'mvn -version'
            }
        }
    }
}

