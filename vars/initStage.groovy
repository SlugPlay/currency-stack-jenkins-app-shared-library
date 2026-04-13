def call() {
    echo 'Init Stage Starting"'

    requestAnalyse()
    dockerHubLogin()

    echo 'Init Stage Done Succesfully!"'
}

def requestAnalyse() {
    env.IMAGE_BASE = 'slugplayworking/currency-app-min'
    env.DOCKERFILE_PATH = 'build/Dockerfile'

    if (env.TAG_NAME) {
        env.IMAGE_TAG = env.TAG_NAME
        env.IMAGE_NAME = "${env.IMAGE_BASE}:${env.IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${env.IMAGE_BASE}:latest"
        env.ENVIROMENT = 'production'
        env.ENTRYPOINT = 'tag'
    } else if (env.BRANCH_NAME == "main" ) {
        env.IMAGE_TAG = env.GIT_COMMIT[0..7]
        env.IMAGE_NAME = "${env.IMAGE_BASE}:${env.IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${env.IMAGE_BASE}:latest-staging"
        env.ENVIROMENT = 'staging'
        env.ENTRYPOINT = 'main-branch'
    } else if (env.CHANGE_ID) {
        env.IMAGE_TAG = env.GIT_COMMIT[0..7]
        env.IMAGE_NAME = "${env.IMAGE_BASE}:${env.IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = 'null'
        env.ENVIROMENT = 'null'
        env.ENTRYPOINT = 'merge-request'
    } else {
        env.IMAGE_TAG = 'null'
        env.IMAGE_NAME = 'null'
        env.IMAGE_NAME_LATEST = 'null'
        env.ENVIROMENT = 'null'
        env.ENTRYPOINT = 'feature-branch'
    }

    echo "IMAGE_TAG: ${env.IMAGE_TAG}"
    echo "IMAGE_NAME: ${env.IMAGE_NAME}"
    echo "IMAGE_NAME_LATEST: ${env.IMAGE_NAME_LATEST}"
    echo "ENVIROMENT: ${env.ENVIROMENT}"
    echo "ENTRYPOINT: ${env.ENTRYPOINT}"
}


def dockerHubLogin() {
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
