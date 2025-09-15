pipeline {
  agent any   // run on a Windows agent

  options {
    ansiColor('xterm')
    timestamps()
    buildDiscarder(logRotator(numToKeepStr: '30'))
  }

  parameters {
    choice(name: 'BROWSER', choices: ['chrome'], description: 'Browser to use')
    string(name: 'BASE_URL', defaultValue: 'https://stageconcept.dwp-estates-integrator.co.uk/DWPStagedEvo/!System/Security/Login.aspx?ReturnUrl=%2fDWPStagedEvo%2f!System%2fTasks%2fF_TASKS%2fViewF_TASKSItems.aspx%3f', description: 'Concept base URL')
    string(name: 'EXTRA_MVN_OPTS', defaultValue: '', description: 'Extra Maven flags (optional)')
  }

  stages {
    stage('Checkout') {
      steps {
        // fetch code from Git (repo details set in Jenkins job config)
        checkout scm
      }
    }

    stage('Prepare config.properties') {
      steps {
        withCredentials([
          usernamePassword(credentialsId: 'concept-login',
                           usernameVariable: 'CONCEPT_USER',
                           passwordVariable: 'CONCEPT_PASS'),
          string(credentialsId: 'supplier-id',
                 variable: 'SUPPLIER_ID')
        ]) {
          // Write config.properties with injected values
          powershell '''
            $configPath = "C:\\PERSONAL\\MAINREPO\\latesttest\\src\\test\\resources\\propertiesfile\\config.properties"
            New-Item -ItemType Directory -Force -Path (Split-Path $configPath) | Out-Null

            @"
browser=${env:BROWSER}
baseUrl=${env:BASE_URL}
concept.id=${env:CONCEPT_USER}
concept.password=${env:CONCEPT_PASS}
concept.supplier.id=${env:SUPPLIER_ID}
"@ | Set-Content -Path $configPath -Encoding UTF8

            Write-Host "✅ config.properties created at $configPath"
            Write-Host "browser=${env:BROWSER}"
            Write-Host "baseUrl=${env:BASE_URL}"
          '''
        }
      }
    }

    stage('Build & Test') {
      steps {
        // run Maven with optional extra flags
        bat 'mvn -B clean test -Dtest=MainRunner'
'
      }
    }
  }

  post {
    always {
      // (optional) archive reports if you generate them later
       archiveArtifacts artifacts: 'target/combined-report/**', fingerprint: true
       archiveArtifacts artifacts: 'src/main/java/conceptmain/logs/app.log', fingerprint: true
    }
  }
}
