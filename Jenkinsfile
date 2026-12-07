
pipeline {

    agent any

    stages {

        stage('GitHub Checkout') {
            steps {
                checkout scm
                echo 'GitHub checkout successful'
            }
        }

        stage('Maven Build') {
            steps {
                dir('TestNG') {
                    bat '"C:\\maven\\apache-maven-3.10.2\\bin\\mvn.cmd" clean compile'
                }
            }
        }

        stage('TestNG Execution') {
            steps {
                dir('TestNG') {
                    bat '"C:\\maven\\apache-maven-3.10.2\\bin\\mvn.cmd" test'
                }
            }
        }
    }

    post {
        always {
            junit testResults: '**/target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true
        }

        success {
            echo 'Automation execution successful!'
        }

        failure {
            echo 'Automation execution failed!'
        }
    }
}
