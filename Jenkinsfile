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
            description: 'Çalıştırılacak senaryoyu seçin'
        )

        string(
            name: 'REPEAT_COUNT',
            defaultValue: '1',
            description: 'Test kaç defa çalıştırılsın?'
        )
    }

    stages {
        stage('Run Tests') {
            steps {
                script {
                    int repeatCount

                    try {
                        repeatCount = params.REPEAT_COUNT.trim().toInteger()
                    } catch (Exception e) {
                        error('Tekrar sayısı geçerli bir tam sayı olmalıdır.')
                    }

                    if (repeatCount < 1 || repeatCount > 100) {
                        error('Tekrar sayısı 1 ile 100 arasında olmalıdır.')
                    }

                    currentBuild.displayName =
                        "#${env.BUILD_NUMBER} - ${params.TEST_CLASS} - ${repeatCount} Tekrar"

                    // Önceki çalıştırmadan kalan siparişleri temizle
                    bat 'if exist order-numbers.txt del order-numbers.txt'

                    def orderList = []

                    for (int i = 1; i <= repeatCount; i++) {

                        echo "========== TEST ${i}/${repeatCount} =========="

                        if (params.TEST_CLASS == 'ALL') {
                            bat 'mvn test'
                        } else {
                            bat "mvn test -DRESET_OTHER_LOCATIONS=${params.RESET_OTHER_LOCATIONS}"
                        }

                        // Sipariş numaralarını oku
                        if (fileExists('order-numbers.txt')) {
                            orderList = readFile('order-numbers.txt')
                                .readLines()
                                .findAll { it.trim() }
                        }

                        // Jenkins açıklamasını güncelle
                        def description = "Senaryo: ${params.TEST_CLASS}\n"
                        description += "Tekrar Sayısı: ${repeatCount}\n\n"

                        orderList.eachWithIndex { order, index ->
                            description += "${index + 1}. Sipariş: ${order}\n"
                        }

                        currentBuild.description = description
                    }

                    echo "Toplam oluşturulan sipariş: ${orderList.size()}"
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