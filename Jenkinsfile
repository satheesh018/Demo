pipeline {
    agent any
    stages {
        stage('Run The code') {
            steps {
                sh '''
                ./gradlew build
                docker stop myapp
                docker rm myapp
                docker rmi myapp_img
                docker build -t myapp_img .
                docker run --name myapp -p 8082:8080 myapp_img
                '''
            }
        }
    }
}
