def call() {
    // This is temprorary function for solve unathenticated pulls limit issue
    withCredentials([
            usernamePassword(
                credentialsId: 'dockerhub-creds',
                usernameVariable: 'DOCKERHUB_USER',
                passwordVariable: 'DOCKERHUB_PASS'
            )
        ]) {
            sh "docker login -u ${DOCKERHUB_USER} -p ${DOCKERHUB_PASS}"
    }
}