pipeline {
  agent any

  tools {
    jdk 'jdk21'
  }

  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }

    stage('Test') {
      steps {
        sh './mvnw --batch-mode clean test'
      }
    }

    stage('Package') {
      steps {
        sh './mvnw --batch-mode -DskipTests package'
      }
    }
  }

  post {
    always {
      archiveArtifacts artifacts: 'target/*.jar', fingerprint: true, onlyIfSuccessful: true
    }
  }
}
