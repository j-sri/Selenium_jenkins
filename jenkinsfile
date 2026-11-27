
pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK'
    }
	triggers {
        cron('H/5 * * * *')
    }
    stages {

        // Stage 1: Checkout source code
        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        // Stage 2: Build the project
        stage('Build') {
            steps {
                echo 'Building the Maven project'
                bat 'mvn clean package -DskipTests'
            }
        }

        // Stage 3: Execute test cases
        stage('Test') {
            steps {
                echo 'Executing test cases'
                bat 'mvn test'
            }
        }

        // Stage 4: Deploy application
        stage('Deploy') {
            steps {
                echo 'Deploying application'
                echo 'Deployment steps can be configured here'
            }
        }
    }

    // Post-build actions
    post {
    always {
        emailext(
            subject: "Jenkins Build: ${currentBuild.currentResult}",
            body: """
                Hello Team,

                Jenkins pipeline execution is completed.

                Project: ${env.JOB_NAME}
                Build Number: ${env.BUILD_NUMBER}
                Build Status: ${currentBuild.currentResult}

                Build URL: ${env.BUILD_URL}

                Regards,
                Jenkins Automation
            """,
            to: 'jupelli.srividya@gmail.com'
        )
    }

    success {
        echo 'Email notification sent for successful build'
    }

    failure {
        echo 'Pipeline failed. Email notification will be sent.'
    }

        always {
            echo 'Publishing test results'
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }

        success {
            echo 'CI/CD Pipeline executed successfully!'
        }

        failure {
            echo 'CI/CD Pipeline failed!'
        }
    }
}
