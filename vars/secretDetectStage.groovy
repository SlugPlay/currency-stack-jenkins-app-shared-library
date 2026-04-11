// def call() {
//     sh 'echo "Starting Secret Detect Test"'
//     sh 'docker run --rm -v $(pwd):/repo trufflesecurity/trufflehog:latest git file:///repo --only-verified --fail'
//     sh 'echo "Secret Detect Test Done Succesfully!"'
// }

def call() {
    echo 'Starting Secret Detect Test'
    docker.image('trufflesecurity/trufflehog:latest').inside("--entrypoint=''") {
        sh 'trufflehog git file://. --only-verified --json --fail'
    }
    echo 'Secret Detect Test Done Succesfully!'
}