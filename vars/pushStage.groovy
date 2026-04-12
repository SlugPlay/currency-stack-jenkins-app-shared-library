def call() {
    def dockerImage = docker.image(env.BUILT_IMAGE)

    docker.withRegistry("https://${env.CI_REGISTRY}", 'jenkins-container-registry') {
        dockerImage.push(env.IMAGE_TAG)
        dockerImage.push('latest')
    }

    echo "Pushed Docker image: ${env.BUILT_IMAGE}"
    sh "docker rmi ${env.BUILT_IMAGE}"
}