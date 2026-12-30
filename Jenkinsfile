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
          description: 'Test kaç defa çalıştırılsın? Örnek: 10'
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

                    for (int i = 1; i <= repeatCount; i++) {

                        echo "========== TEST ${i}/${repeatCount} =========="

                        if (params.TEST_CLASS == 'ALL') {
                            bat 'mvn test'
                        } else {
                            bat "mvn test -Dtest=${params.TEST_CLASS}"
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