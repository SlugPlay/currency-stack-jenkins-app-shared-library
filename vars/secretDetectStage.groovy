// def call() {
//     sh 'echo "Starting Secret Detect Test"'
//     sh 'docker run --rm -v $(pwd):/repo trufflesecurity/trufflehog:latest git file:///repo --only-verified --fail'
//     sh 'echo "Secret Detect Test Done Succesfully!"'
// }

def call() {
    echo 'Starting Secret Detect Test'
    docker.image('trufflesecurity/trufflehog:3.94.3@sha256:8837fd74692f6da826b51bc008b6bcf0dd2d70d31d06792673872a235d9b7e39').inside("--entrypoint=''") {
        sh 'trufflehog git file://. --only-verified --json --fail --no-update'
        sh 'ls -al'
        sh 'pwd'
        sh 'whoami'
    }
    echo 'Secret Detect Test Done Succesfully!'
}