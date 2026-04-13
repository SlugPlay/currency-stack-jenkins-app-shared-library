def call() {
    echo 'Starting Secret Detect Test'

    def trufflehogImage = 'trufflesecurity/trufflehog:3.94.3' +
    '@sha256:8837fd74692f6da826b51bc008b6bcf0dd2d70d31d06792673872a235d9b7e39'

    docker.image(trufflehogImage).inside("--entrypoint=''") {
        sh 'trufflehog git file://. --only-verified --json --fail --no-update > reports/trufflehog-report.json 2>&1'
    }
    archiveArtifacts artifacts: 'reports/trufflehog-report.json', allowEmptyArchive: true

    echo 'Secret Detect Test Done Succesfully!'
}
