def call() {
    def hadolintImage = 'hadolint/hadolint:v2.14.0' +
    '@sha256:27086352fd5e1907ea2b934eb1023f217c5ae087992eb59fde121dce9c9ff21e'

    echo 'Starting Lint Dockerfile Test'
    docker.image(hadolintImage).inside("--entrypoint='' --rm") {
        sh 'hadolint build/Dockerfile'
    }
    echo 'Lint Sorce Dockerfile Done Succesfully!'
}
