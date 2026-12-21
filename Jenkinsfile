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
                    bat 'mvnw.cmd clean package -DskipTests'
                }
            }
        }

        stage('Build Service B') {
            steps {
                 dir('service-b/service-b') {
                    bat 'mvnw.cmd clean package -DskipTests'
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