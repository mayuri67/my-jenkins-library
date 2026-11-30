def call(String imageName, String imageTag) {

    echo "Starting Docker Build"

    echo "Image Name: ${imageName}"

    echo "Image Tag: ${imageTag}"

    sh """
        docker build -t ${imageName}:${imageTag} .
    """

    echo "Docker image created successfully"

}