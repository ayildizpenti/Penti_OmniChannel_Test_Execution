pipeline {
    agent any

    environment {
        MAVEN_HOME = 'C:\\Maven\\apache-maven-3.10.3'
        PATH = "${MAVEN_HOME}\\bin;${env.PATH}"
    }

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
                bat '"C:\\Maven\\apache-maven-3.10.3\\bin\\mvn.cmd" -version'
            }
        }

    }
}
