def call() {
    echo 'Publish Stage Starting"'

    def dockerImage = docker.image(env.BUILT_IMAGE)

    docker.withRegistry('', 'dockerhub-creds') {
        dockerImage.push(env.IMAGE_TAG)
        if (env.ENTRYPOINT == 'tag') {
            dockerImage.push('latest')
            echo "Pushed Docker image: ${env.IMAGE_NAME_LATEST}"
            sh "docker rmi ${env.IMAGE_NAME_LATEST}"
        } else if (env.ENTRYPOINT == 'main-branch') {
            dockerImage.push('latest-staging')
            echo "Pushed Docker image: ${env.IMAGE_NAME_LATEST}"
            sh "docker rmi ${env.IMAGE_NAME_LATEST}"
        }
    }

    echo "Pushed Docker image: ${env.BUILT_IMAGE}"
    sh "docker rmi ${env.BUILT_IMAGE}"

    echo 'Publish Stage Done Succesfully!"'
}
