pipeline {
    agent any
    environment {
        PATH = "C:\\Maven\\apache-maven-3.10.3\\bin;${env.PATH}"
    }
    parameters {
        choice(
            name: 'MarketPlace Test Senaryoları',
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

                    currentBuild.displayName =
                        "#${env.BUILD_NUMBER} - ${params.TEST_CLASS}"

                    // Önceki çalıştırmadan kalan dosyayı sil
                    bat 'if exist order-number.txt del order-number.txt'

                    // Seçilen testi çalıştır
                    if (params.TEST_CLASS == 'ALL') {
                        bat 'mvn clean test'
                    } else {
                        bat "mvn clean test -Dtest=${params.TEST_CLASS}"
                    }

                    // Sipariş numarasını dosyadan oku
                    if (fileExists('order-number.txt')) {

                        def orderNo = readFile('order-number.txt').trim()

                        if (orderNo) {
                            currentBuild.displayName =
                                "#${env.BUILD_NUMBER} - ${params.TEST_CLASS} - ${orderNo}"

                            currentBuild.description =
                                "Senaryo: ${params.TEST_CLASS} | Sipariş: ${orderNo}"
                        }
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