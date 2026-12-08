// JenkinsPipeline.groovy (raiz do repo)
pipeline {
    agent any

    environment {
        HELLO_MESSAGE = 'Hello World'
    }

    stages {
        stage('Hello World') {
            steps {
                echo "${HELLO_MESSAGE}"
            }
        }
    }
}
