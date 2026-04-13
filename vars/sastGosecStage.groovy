def call() {
    echo 'Starting SAST gosec Test'

    def golangImage = 'golang:1.26.1-alpine3.22' +
    '@sha256:07e91d24f6330432729082bb580983181809e0a48f0f38ecde26868d4568c6ac'

    docker.image(golangImage).inside("--entrypoint=''") {
        sh 'GOPATH=/tmp/gopath GOCACHE=/tmp/go-cache GOMODCACHE=/tmp/go-mod-cache go install github.com/securego/gosec/v2/cmd/gosec@latest'
        sh 'ls -al'
        sh 'ls -al reports'
        sh '/tmp/gopath/bin/gosec -fmt sarif -out reports/gosec-report.sarif  ./...'
        sh 'sleep 9999999'
    }
    archiveArtifacts artifacts: 'reports/gosec-report.sarif', allowEmptyArchive: true

    echo 'SAST gosec Test Done Succesfully!'
}
