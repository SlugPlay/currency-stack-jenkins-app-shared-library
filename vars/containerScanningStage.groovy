def call() {
    echo 'Container Scanning Stage Starting"'

    def trivyImage = 'aquasec/trivy:0.69.3' +
    '@sha256:bcc376de8d77cfe086a917230e818dc9f8528e3c852f7b1aff648949b6258d1c'
    def workspace = pwd()

    sh "docker run --rm -v ${workspace}:/app -w /app ${trivyImage} -v ~/.docker/config.json:/root/.docker/config.json:ro image --format json --output reports/trivy-container-report.json --exit-code 1 --severity CRITICAL,HIGH,MEDIUM ${env.BUILT_IMAGE}"
    archiveArtifacts artifacts: 'reports/trivy-container-report.json', allowEmptyArchive: true

    echo 'Container Scanning Stage Done Succesfully!'
}
