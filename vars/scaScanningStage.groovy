def call() {
    echo 'SCA scanning Stage Starting"'

    def grypeImage = 'anchore/grype:v0.111.0' +
    '@sha256:af9f30d1de4ecfbbcd2b674371e8df787879e16832af8ab81551b0bf1ec0ad5b'
    def workspace = pwd()

    sh 'ls -al reports/'

    unstash name: 'sbom-report'

    sh "docker run --rm -v ${workspace}:/app -w /app ${grypeImage} reports/currency-app-min.cdx.json --output json --file reports/grype-sca-report.json"
    archiveArtifacts artifacts: 'reports/grype-sca-report.json', allowEmptyArchive: true

    echo 'SCA scanning Stage Done Succesfully!'
}
