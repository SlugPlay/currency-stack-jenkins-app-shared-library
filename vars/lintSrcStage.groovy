def call() {
    sh 'echo "Starting scanning src"'
    sh 'GOLANGCI_LINT_CACHE=/tmp/golangci-lint GOCACHE=/tmp/go-build GOMODCACHE=/tmp/mod golangci-lint run'
    sh 'echo "Done"'
}