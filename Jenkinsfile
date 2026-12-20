pipeline {
    agent any

    environment {
        MAVEN_HOME = 'C:\\Maven\\apache-maven-3.10.3'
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

        stage('Playwright Testleri') {
            steps {
                bat '"C:\\Maven\\apache-maven-3.10.3\\bin\\mvn.cmd" test'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
