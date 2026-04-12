def call() {
    echo 'Publish Stage Starting"'

    def dockerImage = docker.image(env.BUILT_IMAGE)

    docker.withRegistry('', 'dockerhub-creds') {
        dockerImage.push(env.IMAGE_TAG)
        if (env.TAG_NAME) {
            dockerImage.push('latest')
        } else {
            dockerImage.push('latest-staging')
        }
    }

    echo "Pushed Docker image: ${env.BUILT_IMAGE}"
    sh "docker rmi ${env.BUILT_IMAGE} ${env.IMAGE_NAME_LATEST}"

    echo 'Publish Stage Done Succesfully!"'
}
