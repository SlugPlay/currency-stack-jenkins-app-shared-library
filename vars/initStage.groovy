def call() {
    if (env.TAG_NAME) {
        env.IMAGE_TAG = env.TAG_NAME
        env.IMAGE_NAME = "${IMAGE_BASE}:${IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${IMAGE_BASE}:latest"
    } else {
        env.IMAGE_TAG = env.GIT_COMMIT[0..7]
        env.IMAGE_NAME = "${IMAGE_BASE}:${IMAGE_TAG}"
        env.IMAGE_NAME_LATEST = "${IMAGE_BASE}:latest-staging"
    }

    echo "IMAGE_TAG: ${env.IMAGE_TAG}"
    echo "IMAGE_NAME: ${env.IMAGE_NAME}"
    echo "IMAGE_NAME_LATEST: ${env.IMAGE_NAME_LATEST}"
}
