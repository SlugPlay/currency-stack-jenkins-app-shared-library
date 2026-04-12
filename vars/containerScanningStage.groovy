def call() {
    echo 'Container Scanning Stage Starting"'

    def grypeImage = 'anchore/grype:v0.111.0' +
    '@sha256:af9f30d1de4ecfbbcd2b674371e8df787879e16832af8ab81551b0bf1ec0ad5b'

    docker.image(grypeImage).inside("--entrypoint=''") {
        sh "grype ${env.BUILT_IMAGE}"
    }

    echo 'Container Scanning Stage Done Succesfully!'
}
