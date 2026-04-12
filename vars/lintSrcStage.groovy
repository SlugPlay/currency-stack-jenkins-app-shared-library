def call() {
    def golangciImage = 'golangci/golangci-lint:v2.11.4' +
    '@sha256:72bcd68512b4e27540dd3a778a1b7afd45759d8145cfb3c089f1d7af53e718e9'

    echo 'Starting Lint Sorce Code Test"'
    docker.image(golangciImage).inside("--entrypoint='' --rm") {
        sh 'GOLANGCI_LINT_CACHE=/tmp/golangci-lint GOCACHE=/tmp/go-build GOMODCACHE=/tmp/mod golangci-lint run'
    }
    echo 'Lint Sorce Code Test Done Succesfully!'
}
