def call() {
    sh 'echo "Starting Lint Sorce Code Test"'
    sh 'GOLANGCI_LINT_CACHE=/tmp/golangci-lint GOCACHE=/tmp/go-build GOMODCACHE=/tmp/mod golangci-lint run'
    sh 'echo "Lint Sorce Code Test Done Succesfully!"'
}