
node {
    stage('SCM') {
        checkout scm
    }

    stage('Build and Test') {
        def mvn = tool 'Default Maven'
        bat "\"${mvn}\\bin\\mvn.cmd\" clean verify"
    }

    stage('SonarQube Analysis') {
        def mvn = tool 'Default Maven'

        withSonarQubeEnv('SonarQube-Local') {
            bat "\"${mvn}\\bin\\mvn.cmd\" org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=secondassessment -Dsonar.projectName=\"Second Assessment\""
        }
    }
}
