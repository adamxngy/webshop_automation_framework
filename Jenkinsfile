pipeline {
    agent {
            label 'windows-agent'
        }

    tools {
        jdk 'jdk-17'
        maven 'Maven3'
    }

    options {
    disableConcurrentBuilds()}

    parameters {
        choice(
            name: 'browser',
            choices: ['chrome', 'firefox'],
            description: 'Select browser'
        )

        choice(
            name: 'environment',
            choices: ['qa', 'dev'],
            description: 'Select environment'
        )

        choice(
            name: 'suite',
            choices: ['smoke', 'regression'],
            description: 'Select test suite'
        )
    }

    stages {
        stage('Run Automated Tests') {
            steps {
                    withCredentials([
                        usernamePassword(
                            credentialsId: 'dws-credentials',
                            usernameVariable: 'DWS_EMAIL',
                            passwordVariable: 'DWS_PASSWORD'
                        )
                    ]) {
                        bat 'if exist screenshots rmdir /s /q screenshots'
                        bat "mvn clean test -Dbrowser=${params.browser} -Denvironment=${params.environment} -Dsuite=${params.suite} -Dheadless=true"
                    }
            }
        }
    }

    post {
        always {
                archiveArtifacts(
                    artifacts: 'screenshots/*.png, logs/*.log',
                    allowEmptyArchive: true
                )
                junit 'target/surefire-reports/TEST-*.xml'
        }
    }
}