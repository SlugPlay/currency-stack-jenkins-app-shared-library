def call() {
    echo 'Init Stage Starting"'

    createDockerTags()
    dockerHubLogin()

    echo 'Init Stage Done Succesfully!"'
}

def createDockerTags() {
    env.IMAGE_BASE = 'slugplayworking/currency-app-min'
    env.DOCKERFILE_PATH = 'build/Dockerfile'

    if (env.TAG_NAME) {
        env.IMAGE_TAG = env.TAG_NAME
        env.IMAGE_NAME = "${env.IMAGE_BASE}:${env.IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${env.IMAGE_BASE}:latest"
        env.ENVIROMENT = 'productions'
    } else {
        env.IMAGE_TAG = env.GIT_COMMIT[0..7]
        env.IMAGE_NAME = "${env.IMAGE_BASE}:${env.IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${env.IMAGE_BASE}:latest-staging"
        env.ENVIROMENT = 'staging'
    }

    echo "IMAGE_TAG: ${env.IMAGE_TAG}"
    echo "IMAGE_NAME: ${env.IMAGE_NAME}"
    echo "IMAGE_NAME_LATEST: ${env.IMAGE_NAME_LATEST}"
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
