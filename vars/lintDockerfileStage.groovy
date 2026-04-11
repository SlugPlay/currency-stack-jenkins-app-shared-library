def call() {
    sh 'echo "Starting Lint Dockerfile Test"'
    sh 'docker run --rm -i hadolint/hadolint < build/Dockerfile'
    sh 'echo "Lint Sorce Dockerfile Done Succesfully!"'
}