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

                    currentBuild.displayName = "#${env.BUILD_NUMBER} - ${params.TEST_CLASS}"

                    if (params.TEST_CLASS == 'ALL') {
                        bat 'mvn clean test'
                    } else {
                        bat "mvn clean test -Dtest=${params.TEST_CLASS}"
                    }

                    // Test loglarından sipariş numarasını oku
                    def logFile = 'target/surefire-reports'

                    def orderNumber = bat(
                        script: '''
                            @echo off
                            findstr /S /C:"Created Order :" target\\surefire-reports\\*.txt
                            exit /b 0
                        ''',
                        returnStdout: true
                    ).trim()

                    if (orderNumber) {
                        def matcher = (orderNumber =~ /Created Order\\s*:\\s*(\\d+)/)

                        if (matcher.find()) {
                            def orderNo = matcher.group(1)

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