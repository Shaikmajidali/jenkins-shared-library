def call(String imageName, String tag = 'latest') {
    if (!imageName?.trim()) {
        error 'Docker image name is required'
    }

    echo "Building Docker image ${imageName}:${tag}..."
    sh "docker build -t ${imageName}:${tag} ."
    echo 'Docker image built successfully'
}
