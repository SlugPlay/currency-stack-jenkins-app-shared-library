def call() {
    echo 'Starting SAST gosec Test'

    def gosecImage = 'securego/gosec:2.24.6' +
    '@sha256:2cf71ea78210c496c65e3a987576a9c8317b68e20f2960520b3f6f8f9f539be5'
    def workspace = pwd()

    sh "docker run --rm -v ${workspace}:/app -w /app ${gosecImage} gosec -fmt sarif -out reports/gosec-report.sarif ./..."
    archiveArtifacts artifacts: 'reports/gosec-report.sarif', allowEmptyArchive: true

    echo 'SAST gosec Test Done Succesfully!'
}
