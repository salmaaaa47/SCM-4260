pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Service A') {
            steps {
                dir('service-a') {
                    bat 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Build Service B') {
            steps {
                 {dir('service-b/service-b') {
                    bat 'mvn clean package -DskipTests'
                }
            }
        }

    }

    post {
        success {
            echo 'Project built successfully.'
        }

        failure {
            echo 'Build failed.'
        }
    }
}