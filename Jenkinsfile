pipeline {
    agent any

    stages {
        stage('Prepare') {
            steps {
                dir('test1/src') { 
                    echo 'Moved into the project folder...'
                    
                    // Compile Step
                    echo 'Compiling...'
                    sh 'javac test1.java' 
                    
                    // Execution Step
                    echo 'Executing...'
                    sh 'java test1'
                }
            }
        }
    }
}
