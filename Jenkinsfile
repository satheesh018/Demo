pipeline {
    agent any
    environment {
        JAVA_HOME = '/usr/lib/jvm/temurin-17'
        PATH = "${JAVA_HOME}/bin:${env.PATH}"
    }

    stages {
        stage('Build Jar'){
            steps {
                sh './gradlew clean build'
            }
        }

        stage('Build Image') {
            steps {
                sh 'docker build -t myapp_img .'
            }
        }
        stage('Deploy') {
            steps {
                sh '''
                docker rm -f myapp || true
                docker run -d --name myapp -p 8082:8080 myapp_img
                '''
            }
        }
    }
}
