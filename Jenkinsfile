pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Environment') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Run TestNG Tests') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {

            // Publish TestNG Results
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/TEST-*.xml'

            // Publish Extent HTML Report
            publishHTML(target: [
                reportDir: 'target/extentReport',
                reportFiles: 'index.html',
                reportName: 'Calculator Extent Report',
                keepAll: true,
                alwaysLinkToLastBuild: true,
                allowMissing: true
            ])

            // Archive Extent Report
            archiveArtifacts(
                artifacts: 'target/extentReport/**',
                allowEmptyArchive: true
            )

            // Send Email with Extent Report Attachment
            emailext(
                to: 'dileepkumarpaidi@gmail.com',
                subject: "Calculator Test Results - Build #${BUILD_NUMBER} - ${currentBuild.currentResult}",
                mimeType: 'text/html',
                body: """
                    <html>
                    <body>
                        <h2>Calculator Automation Test Results</h2>

                        <p><b>Job:</b> ${JOB_NAME}</p>
                        <p><b>Build Number:</b> ${BUILD_NUMBER}</p>
                        <p><b>Build Status:</b> ${currentBuild.currentResult}</p>

                        <p>
                            <b>Jenkins Build URL:</b>
                            <a href="${BUILD_URL}">${BUILD_URL}</a>
                        </p>

                        <p>Extent HTML report is attached to this email.</p>
                    </body>
                    </html>
                """,
                attachmentsPattern: 'target/extentReport/index.html',
                from: 'dileepkumarbennavara@gmail.com'
            )
        }
    }
}