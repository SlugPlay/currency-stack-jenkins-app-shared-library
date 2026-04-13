def call() {
    echo 'Publish Stage Starting"'

    def dockerImage = docker.image(env.BUILT_IMAGE)

    docker.withRegistry('', 'dockerhub-creds') {
        dockerImage.push(env.IMAGE_TAG)
        if (env.ENTRYPOINT == 'tag') {
            dockerImage.push('latest')
        } else if (env.ENTRYPOINT == 'main-branch') {
            dockerImage.push('latest-staging')
        }
    }

    echo "Pushed Docker image: ${env.BUILT_IMAGE}"
    sh "docker rmi ${env.BUILT_IMAGE} ${env.IMAGE_NAME_LATEST}"

    echo 'Publish Stage Done Succesfully!"'
}
