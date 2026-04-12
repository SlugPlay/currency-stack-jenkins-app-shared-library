def call() {
    def dockerImage = docker.build("${env.IMAGE_NAME}", "-f ${env.DOCKERFILE_PATH} .")

    env.BUILT_IMAGE = dockerImage.id
    echo "Built Docker image: ${env.BUILT_IMAGE}"
}
