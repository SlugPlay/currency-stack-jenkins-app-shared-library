def call() {
    echo 'SCA scanning Stage Starting"'

    def trivyImage = 'aquasec/trivy:0.69.3' +
    '@sha256:bcc376de8d77cfe086a917230e818dc9f8528e3c852f7b1aff648949b6258d1c'
    def workspace = pwd()

    sh 'ls -al reports/'

    sh "docker run --rm \
        -v ${workspace}:/app \
        -v ${HOME}/.docker/config.json:/root/.docker/config.json:ro \
        -e DOCKER_CONFIG=/root/.docker \
        -w /app \
        ${trivyImage} \
        sbom \
        --format json \
        --output reports/trivy-sca-report.json \
        --exit-code 1 \
        --severity CRITICAL,HIGH,MEDIUM \
        reports/currency-app-min.cdx.json"
    archiveArtifacts artifacts: 'reports/trivy-sca-report.json', allowEmptyArchive: true

    echo 'SCA scanning Stage Done Succesfully!'
}
