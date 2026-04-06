pipeline {
    agent any

    stages {
        stage('Clone') {
            steps {
                git 'https://github.com/naveen252006/list-management-system.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
    }
}