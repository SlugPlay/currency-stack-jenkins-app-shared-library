def call() {
    def semgrepImage = 'semgrep/semgrep:1.159.0' +
    '@sha256:d7d67e1e0c0ed26278ab35f0be082f0afdfd7a880f4927aee86f8127fdbce617'

    echo 'Starting SAST Test'
    docker.image(semgrepImage).inside("--entrypoint=''") {
        sh 'semgrep ci --config auto'
    }
    echo 'SAST Test Done Succesfully!'
}
