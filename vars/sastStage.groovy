def call() {
    def semgrepImage = 'semgrep/semgrep:1.159.0-nonroot' +
    '@sha256:892ae188a616ee77e5fb6d151602283cb9ec2ed5d4cf5f45f7eace619d9e685b'

    echo 'Starting SAST Test'
    docker.image(semgrepImage).inside("--entrypoint='' --rm") {
        sh 'semgrep ci --config auto'
    }
    echo 'SAST Test Done Succesfully!'
}
