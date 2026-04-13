def call() {
    echo 'Starting SAST Test'

    def semgrepImage = 'semgrep/semgrep:1.159.0' +
    '@sha256:d7d67e1e0c0ed26278ab35f0be082f0afdfd7a880f4927aee86f8127fdbce617'
    def workspace = pwd()

    sh "docker run --rm -v ${workspace}:/src -w /src ${semgrepImage} semgrep ci --oss-only --no-suppress-errors --config=auto --sarif --output=reports/semgrep-report.sarif"
    archiveArtifacts artifacts: 'reports/semgrep-report.sarif', allowEmptyArchive: true

    echo 'SAST Test Done Succesfully!'
}
