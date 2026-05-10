def call() {
    echo 'SBOM Generating Stage Starting"'

    def syftImage = 'anchore/syft:v1.42.4' +
    '@sha256:e9f29bec38cc856bfd3a7966d2f99711b5b244a531bf121da9de3b47789eecfa'
    def workspace = pwd()

    sh "docker run --rm \
        -v ${workspace}:/app \
        -v ${HOME}/.docker/config.json:/root/.docker/config.json:ro \
        -e DOCKER_CONFIG=/root/.docker \
        -w /app \
        ${syftImage} \
        ${env.BUILT_IMAGE} \
        -o cyclonedx-json=reports/currency-app-min.cdx.json"
    archiveArtifacts artifacts: 'reports/currency-app-min.cdx.json', allowEmptyArchive: true

    sh 'ls -la reports/'
    sh 'cat reports/currency-app-min.cdx.json'

    echo 'SBOM Generating Stage Done Succesfully!'
}
