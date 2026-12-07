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
                bat '"C:\\maven\\apache-maven-3.10.2\\bin\\mvn.cmd" clean compile'
            }
        }

        stage('TestNG Execution') {
            steps {
                bat '"C:\\maven\\apache-maven-3.10.2\\bin\\mvn.cmd" test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/TEST-*.xml'
        }

        success {
            echo 'Automation execution successful!'
        }

        failure {
            echo 'Automation execution failed!'
        }
    }
}
