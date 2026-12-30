pipeline {
    agent any
    environment {
        PATH = "C:\\Maven\\apache-maven-3.10.3\\bin;${env.PATH}"
    }
    parameters {
        choice(
            name: 'TEST_CLASS',
            choices: [
                'MP_SingleLine_Ekol',
                'MP_MultiLine_Ekol',
                'ALL'
            ],
            description: 'Çalıştırmak istediğiniz testi seçin'
        )
    }

    stages {
        stage('Run Tests') {
            steps {
                script {
                    // Jenkins Build ekranında senaryo adını göster
                        currentBuild.displayName = "#${env.BUILD_NUMBER} - ${params.TEST_CLASS}"

                        // Build açıklamasına da senaryoyu ekle
                        currentBuild.description = "Çalıştırılan Senaryo: ${params.TEST_CLASS}"

                        if (params.TEST_CLASS == 'ALL') {
                            bat 'mvn clean test'
                        } else {
                            bat "mvn clean test -Dtest=${params.TEST_CLASS}"
                        }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }
    }
}