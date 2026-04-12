def call() {
    echo 'SBOM Generating Stage Starting"'

    def syftImage = 'anchore/syft:v1.42.4' +
    '@sha256:e9f29bec38cc856bfd3a7966d2f99711b5b244a531bf121da9de3b47789eecfa'

    sh "docker run --rm ${syftImage} syft ${env.BUILT_IMAGE} -o table -o cyclonedx-json=reports/currency-app-min.cdx.json"
    archiveArtifacts artifacts: 'reports/currency-app-min.cdx.json', allowEmptyArchive: true

    echo 'SBOM Generating Stage Done Succesfully!'
}
