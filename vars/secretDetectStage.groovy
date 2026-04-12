def call() {
    def trufflehogImage = 'trufflesecurity/trufflehog:3.94.3' +
    '@sha256:8837fd74692f6da826b51bc008b6bcf0dd2d70d31d06792673872a235d9b7e39'

    echo 'Starting Secret Detect Test'
    docker.image(trufflehogImage).inside("--entrypoint='' --rm") {
        sh 'trufflehog git file://. --only-verified --json --fail --no-update'
    }
    echo 'Secret Detect Test Done Succesfully!'
}
